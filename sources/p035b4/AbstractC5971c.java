package p035b4;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: ResourceCursorAdapter.java */
/* renamed from: b4.c */
/* loaded from: classes.dex */
public abstract class AbstractC5971c extends AbstractC5969a {

    /* renamed from: l */
    public int f31288l;

    /* renamed from: m */
    public int f31289m;

    /* renamed from: n */
    public LayoutInflater f31290n;

    @Deprecated
    public AbstractC5971c(Context context, int i14, Cursor cursor, boolean z14) {
        super(context, cursor, z14);
        this.f31289m = i14;
        this.f31288l = i14;
        this.f31290n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p035b4.AbstractC5969a
    /* renamed from: f */
    public View mo26720f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f31290n.inflate(this.f31289m, viewGroup, false);
    }

    @Override // p035b4.AbstractC5969a
    /* renamed from: g */
    public View mo5917g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f31290n.inflate(this.f31288l, viewGroup, false);
    }
}
