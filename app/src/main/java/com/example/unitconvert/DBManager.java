package com.example.unitconvert;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

public class DBManager {

    private Databasehelper dbHelper;
    private Context context;
    private SQLiteDatabase database;

    //constructors
    public DBManager(Context c){
        context = c;
    }

    public DBManager open() throws SQLException{
        dbHelper = new Databasehelper(context);
        database = dbHelper.getWritableDatabase();
        return this;
    }

    public void close(){
        dbHelper.close();
    }

    public void insert(String name, String desc){
        ContentValues contentValues = new ContentValues();
        contentValues.put(Databasehelper.SUBJECT,name);
        contentValues.put(Databasehelper.DESC,desc);
        database.insert(Databasehelper.TABLE_NAME, null,contentValues);
    }

    public Cursor fetch(){
        String[] Columns = new String[]{Databasehelper.ID,
                Databasehelper.SUBJECT,Databasehelper.DESC
        };
        Cursor cursor = database.query(Databasehelper.TABLE_NAME,
                Columns,
                null,
                null,
                null,
                null,
                null
                );

        if(cursor != null){
            cursor.moveToFirst();
        }
        return cursor;
    }

    public int update(long id, String name, String desc){
        ContentValues contentValues = new ContentValues();
        contentValues.put(Databasehelper.SUBJECT,name);
        contentValues.put(Databasehelper.DESC,desc);
        int i = database.update(Databasehelper.TABLE_NAME,contentValues, Databasehelper.ID +"="+ id, null);
        return i;
    }

    public void delete(long id){
        database.delete(Databasehelper.TABLE_NAME, Databasehelper.ID+ "="+ id, null);
    }


}
