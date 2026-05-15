package com.example.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class ChamadoDAO extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "chamados.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "chamados";

    public ChamadoDAO(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_NAME + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "titulo TEXT, " +
                "data TEXT, " +
                "descricao TEXT, " +
                "local TEXT, " +
                "tipo TEXT, " +
                "status TEXT, " +
                "solucao TEXT" +
                ");";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long inserirChamado(Chamado c) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("titulo", c.getTitulo());
        values.put("data", c.getData());
        values.put("descricao", c.getDescricao());
        values.put("local", c.getLocal());
        values.put("tipo", c.getTipo());
        values.put("status", c.getStatus());
        values.put("solucao", c.getSolucao());

        return db.insert(TABLE_NAME, null, values);
    }

    public ArrayList<Chamado> listarChamados() {
        ArrayList<Chamado> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY id DESC", null);

            if (cursor.moveToFirst()) {
                do {
                    Chamado c = new Chamado();
                    c.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                    c.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow("titulo")));
                    c.setData(cursor.getString(cursor.getColumnIndexOrThrow("data")));
                    c.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow("descricao")));
                    c.setLocal(cursor.getString(cursor.getColumnIndexOrThrow("local")));
                    c.setTipo(cursor.getString(cursor.getColumnIndexOrThrow("tipo")));
                    c.setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")));
                    c.setSolucao(cursor.getString(cursor.getColumnIndexOrThrow("solucao")));
                    lista.add(c);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
        }
        return lista;
    }

    public ArrayList<Chamado> listarPorStatus(String status) {
        ArrayList<Chamado> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME + " WHERE status = ? ORDER BY id DESC",
                new String[]{status}
        );

        if (cursor.moveToFirst()) {
            do {
                Chamado c = new Chamado();
                c.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                c.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow("titulo")));
                c.setData(cursor.getString(cursor.getColumnIndexOrThrow("data")));
                c.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow("descricao")));
                c.setLocal(cursor.getString(cursor.getColumnIndexOrThrow("local")));
                c.setTipo(cursor.getString(cursor.getColumnIndexOrThrow("tipo")));
                c.setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")));
                c.setSolucao(cursor.getString(cursor.getColumnIndexOrThrow("solucao")));
                lista.add(c);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public ArrayList<Chamado> listarPorData(String data) {
        ArrayList<Chamado> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_NAME + " WHERE data = ? ORDER BY id DESC",
                new String[]{data}
        );

        if (cursor.moveToFirst()) {
            do {
                Chamado c = new Chamado();
                c.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                c.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow("titulo")));
                c.setData(cursor.getString(cursor.getColumnIndexOrThrow("data")));
                c.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow("descricao")));
                c.setLocal(cursor.getString(cursor.getColumnIndexOrThrow("local")));
                c.setTipo(cursor.getString(cursor.getColumnIndexOrThrow("tipo")));
                c.setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")));
                c.setSolucao(cursor.getString(cursor.getColumnIndexOrThrow("solucao")));
                lista.add(c);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public int atualizarChamado(Chamado c) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("status", c.getStatus());
        values.put("solucao", c.getSolucao());

        return db.update(TABLE_NAME, values, "id = ?", new String[]{String.valueOf(c.getId())});
    }
}