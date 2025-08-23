package eo3;

import androidx.annotation.NonNull;

/* compiled from: HeartBeatInfo.java */
/* renamed from: eo3.j */
/* loaded from: classes10.dex */
public interface InterfaceC25366j {

    /* compiled from: HeartBeatInfo.java */
    /* renamed from: eo3.j$a */
    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* renamed from: d */
        public final int f91424d;

        a(int i14) {
            this.f91424d = i14;
        }

        /* renamed from: b */
        public int m75245b() {
            return this.f91424d;
        }
    }

    @NonNull
    /* renamed from: a */
    a mo75240a(@NonNull String str);
}
