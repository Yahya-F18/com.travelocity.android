package p762y2;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.C3712a;
import java.util.HashMap;
import java.util.HashSet;
import p725x2.AbstractC81462d;

/* compiled from: Key.java */
/* renamed from: y2.d */
/* loaded from: classes.dex */
public abstract class AbstractC84671d {

    /* renamed from: f */
    public static int f348649f = -1;

    /* renamed from: a */
    public int f348650a;

    /* renamed from: b */
    public int f348651b;

    /* renamed from: c */
    public String f348652c;

    /* renamed from: d */
    public int f348653d;

    /* renamed from: e */
    public HashMap<String, C3712a> f348654e;

    public AbstractC84671d() {
        int i14 = f348649f;
        this.f348650a = i14;
        this.f348651b = i14;
        this.f348652c = null;
    }

    /* renamed from: a */
    public abstract void mo266470a(HashMap<String, AbstractC81462d> map);

    @Override // 
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC84671d clone();

    /* renamed from: c */
    public AbstractC84671d mo266472c(AbstractC84671d abstractC84671d) {
        this.f348650a = abstractC84671d.f348650a;
        this.f348651b = abstractC84671d.f348651b;
        this.f348652c = abstractC84671d.f348652c;
        this.f348653d = abstractC84671d.f348653d;
        this.f348654e = abstractC84671d.f348654e;
        return this;
    }

    /* renamed from: d */
    public abstract void mo266473d(HashSet<String> hashSet);

    /* renamed from: e */
    public abstract void mo266474e(Context context, AttributeSet attributeSet);

    /* renamed from: g */
    public AbstractC84671d m266476g(int i14) {
        this.f348651b = i14;
        return this;
    }

    /* renamed from: f */
    public void mo266475f(HashMap<String, Integer> map) {
    }
}
