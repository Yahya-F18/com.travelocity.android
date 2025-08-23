package ee0;

import ce0.EnumC8009a;
import ce0.EnumC8011c;

/* compiled from: DiskCacheStrategy.java */
/* renamed from: ee0.j */
/* loaded from: classes17.dex */
public abstract class AbstractC24619j {

    /* renamed from: a */
    public static final AbstractC24619j f87836a = new a();

    /* renamed from: b */
    public static final AbstractC24619j f87837b = new b();

    /* renamed from: c */
    public static final AbstractC24619j f87838c = new c();

    /* renamed from: d */
    public static final AbstractC24619j f87839d = new d();

    /* renamed from: e */
    public static final AbstractC24619j f87840e = new e();

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: ee0.j$a */
    public class a extends AbstractC24619j {
        @Override // ee0.AbstractC24619j
        /* renamed from: a */
        public boolean mo72787a() {
            return true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: b */
        public boolean mo72788b() {
            return true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: c */
        public boolean mo72789c(EnumC8009a enumC8009a) {
            return enumC8009a == EnumC8009a.REMOTE;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: d */
        public boolean mo72790d(boolean z14, EnumC8009a enumC8009a, EnumC8011c enumC8011c) {
            return (enumC8009a == EnumC8009a.RESOURCE_DISK_CACHE || enumC8009a == EnumC8009a.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: ee0.j$b */
    public class b extends AbstractC24619j {
        @Override // ee0.AbstractC24619j
        /* renamed from: a */
        public boolean mo72787a() {
            return false;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: b */
        public boolean mo72788b() {
            return false;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: c */
        public boolean mo72789c(EnumC8009a enumC8009a) {
            return false;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: d */
        public boolean mo72790d(boolean z14, EnumC8009a enumC8009a, EnumC8011c enumC8011c) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: ee0.j$c */
    public class c extends AbstractC24619j {
        @Override // ee0.AbstractC24619j
        /* renamed from: a */
        public boolean mo72787a() {
            return true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: b */
        public boolean mo72788b() {
            return false;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: c */
        public boolean mo72789c(EnumC8009a enumC8009a) {
            return (enumC8009a == EnumC8009a.DATA_DISK_CACHE || enumC8009a == EnumC8009a.MEMORY_CACHE) ? false : true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: d */
        public boolean mo72790d(boolean z14, EnumC8009a enumC8009a, EnumC8011c enumC8011c) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: ee0.j$d */
    public class d extends AbstractC24619j {
        @Override // ee0.AbstractC24619j
        /* renamed from: a */
        public boolean mo72787a() {
            return false;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: b */
        public boolean mo72788b() {
            return true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: c */
        public boolean mo72789c(EnumC8009a enumC8009a) {
            return false;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: d */
        public boolean mo72790d(boolean z14, EnumC8009a enumC8009a, EnumC8011c enumC8011c) {
            return (enumC8009a == EnumC8009a.RESOURCE_DISK_CACHE || enumC8009a == EnumC8009a.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: ee0.j$e */
    public class e extends AbstractC24619j {
        @Override // ee0.AbstractC24619j
        /* renamed from: a */
        public boolean mo72787a() {
            return true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: b */
        public boolean mo72788b() {
            return true;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: c */
        public boolean mo72789c(EnumC8009a enumC8009a) {
            return enumC8009a == EnumC8009a.REMOTE;
        }

        @Override // ee0.AbstractC24619j
        /* renamed from: d */
        public boolean mo72790d(boolean z14, EnumC8009a enumC8009a, EnumC8011c enumC8011c) {
            return ((z14 && enumC8009a == EnumC8009a.DATA_DISK_CACHE) || enumC8009a == EnumC8009a.LOCAL) && enumC8011c == EnumC8011c.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo72787a();

    /* renamed from: b */
    public abstract boolean mo72788b();

    /* renamed from: c */
    public abstract boolean mo72789c(EnumC8009a enumC8009a);

    /* renamed from: d */
    public abstract boolean mo72790d(boolean z14, EnumC8009a enumC8009a, EnumC8011c enumC8011c);
}
