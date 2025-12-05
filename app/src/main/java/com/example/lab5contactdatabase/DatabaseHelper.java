package com.example.lab5contactdatabase;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.ContactsContract;
import android.content.Context;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Defining database fields
    private static final String DATABASE_NAME = "contact_details";
    private static final String ID_COLUMN_NAME = "person_id";
    private static final String NAME_COLUMN_NAME = "name";
    private static final String DOB_COLUMN_NAME = "dob";
    private static final String EMAIL_COLUMN_NAME = "email";
    private static final String AVATAR_COLUMN_NAME = "avatar";



    private final SQLiteDatabase database;

    //Query to create a database
    private static final String DATABASE_CREATE_QUERY = String.format(
            "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s TEXT, %s TEXT, %s INTEGER)",
            DATABASE_NAME, ID_COLUMN_NAME, NAME_COLUMN_NAME, DOB_COLUMN_NAME, EMAIL_COLUMN_NAME, AVATAR_COLUMN_NAME);
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 2);
        database = getWritableDatabase();
    }

    @Override
    //When this method is called, create the contacts database.
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(DATABASE_CREATE_QUERY);
    }

    // Updating the database when version changes.
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS contact_details");
        onCreate(db);
    }

    public long insertDetails(String name, String dob, String email, int avatarResId) {
        //Query the database to add in the new database the new contact.
        ContentValues rowValues = new ContentValues();
        rowValues.put(NAME_COLUMN_NAME, name);
        rowValues.put(DOB_COLUMN_NAME, dob);
        rowValues.put(EMAIL_COLUMN_NAME, email);
        rowValues.put(AVATAR_COLUMN_NAME, avatarResId);
        return database.insertOrThrow(DATABASE_NAME, null, rowValues);
    }

    public List<Contact> getAllContacts() {
        //Defining a list
        List<Contact> list = new ArrayList<>();

        //Query to search from database, ordered alphabetically.
        Cursor results = database.query(DATABASE_NAME,
                new String[]{"person_id", "name", "dob", "email", "avatar"},
                null, null, null, null, "name");

        results.moveToFirst();
        // Iterate through the values, adding them to the list.
        while (!results.isAfterLast()) {

            int id = results.getInt(0);
            String name = results.getString(1);
            String dob = results.getString(2);
            String email = results.getString(3);
            int avatarResId = results.getInt(4);  // new column

            list.add(new Contact(id, name, dob, email, avatarResId));

            results.moveToNext();
        }

        results.close();
        return list;
    }

    public void deleteAllContacts() {
        //Deleting all contacts from database.
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("contact_details", null, null);
        db.execSQL("DELETE FROM SQLITE_SEQUENCE WHERE NAME='contact_details'");
    }

}
