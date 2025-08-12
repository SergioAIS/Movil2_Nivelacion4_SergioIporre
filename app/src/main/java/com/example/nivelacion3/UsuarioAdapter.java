package com.example.nivelacion3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class UsuarioAdapter {
    private Context context;
    private List<Usuario> listaUsuarios;

    public UsuarioAdapter(Context context, List<Usuario> listaUsuarios) {
        super(context, resource, listaUsuarios);
        this.context=context;
        this.listaUsuarios=listaUsuarios;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return super.getView(position, convertView, parent);
    }
}
