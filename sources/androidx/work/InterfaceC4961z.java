package androidx.work;

import androidx.annotation.NonNull;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;

/* compiled from: Operation.java */
/* renamed from: androidx.work.z */
/* loaded from: classes12.dex */
public interface InterfaceC4961z {

    /* renamed from: a */
    public static final b.c f27067a;

    /* renamed from: b */
    public static final b.C89279b f27068b;

    /* compiled from: Operation.java */
    /* renamed from: androidx.work.z$b */
    public static abstract class b {

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.z$b$a */
        public static final class a extends b {

            /* renamed from: a */
            public final Throwable f27069a;

            public a(@NonNull Throwable th4) {
                this.f27069a = th4;
            }

            @NonNull
            /* renamed from: a */
            public Throwable m23616a() {
                return this.f27069a;
            }

            @NonNull
            public String toString() {
                return "FAILURE (" + this.f27069a.getMessage() + ")";
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.z$b$b, reason: collision with other inner class name */
        public static final class C89279b extends b {
            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }

            public C89279b() {
            }
        }

        /* compiled from: Operation.java */
        /* renamed from: androidx.work.z$b$c */
        public static final class c extends b {
            @NonNull
            public String toString() {
                return ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS;
            }

            public c() {
            }
        }
    }

    static {
        f27067a = new b.c();
        f27068b = new b.C89279b();
    }
}
