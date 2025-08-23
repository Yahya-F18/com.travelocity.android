package ke2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyRatingData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \t2\u00020\u0001:\u000b\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\t\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\n\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m122960d2 = {"Lke2/c;", "", "", "value", "<init>", "(D)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "b", "e", PhoneLaunchActivity.TAG, "g", "j", "k", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lke2/c$b;", "Lke2/c$c;", "Lke2/c$d;", "Lke2/c$e;", "Lke2/c$f;", "Lke2/c$g;", "Lke2/c$h;", "Lke2/c$i;", "Lke2/c$j;", "Lke2/c$k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke2.c */
/* loaded from: classes19.dex */
public abstract class AbstractC40281c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final double value;

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lke2/c$a;", "", "<init>", "()V", "", "rating", "Lke2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(D)Lke2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC40281c m121013a(double rating) {
            e eVar = e.f156697c;
            if (Double.compare(rating, eVar.getValue()) == 0) {
                return eVar;
            }
            f fVar = f.f156698c;
            if (Double.compare(rating, fVar.getValue()) == 0) {
                return fVar;
            }
            g gVar = g.f156699c;
            if (Double.compare(rating, gVar.getValue()) == 0) {
                return gVar;
            }
            j jVar = j.f156702c;
            if (Double.compare(rating, jVar.getValue()) == 0) {
                return jVar;
            }
            k kVar = k.f156703c;
            if (Double.compare(rating, kVar.getValue()) == 0) {
                return kVar;
            }
            h hVar = h.f156700c;
            if (Double.compare(rating, hVar.getValue()) == 0) {
                return hVar;
            }
            i iVar = i.f156701c;
            if (Double.compare(rating, iVar.getValue()) == 0) {
                return iVar;
            }
            c cVar = c.f156695c;
            if (Double.compare(rating, cVar.getValue()) == 0) {
                return cVar;
            }
            d dVar = d.f156696c;
            return Double.compare(rating, dVar.getValue()) == 0 ? dVar : b.f156694c;
        }

        public Companion() {
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$b;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$b */
    public static final class b extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final b f156694c = new b();

        public b() {
            super(5.0d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$c;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$c */
    public static final class c extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final c f156695c = new c();

        public c() {
            super(4.0d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$d;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$d */
    public static final class d extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final d f156696c = new d();

        public d() {
            super(4.5d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$e;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$e */
    public static final class e extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final e f156697c = new e();

        public e() {
            super(0.5d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$f;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$f */
    public static final class f extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final f f156698c = new f();

        public f() {
            super(1.0d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$g;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$g */
    public static final class g extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final g f156699c = new g();

        public g() {
            super(1.5d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$h;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$h */
    public static final class h extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final h f156700c = new h();

        public h() {
            super(3.0d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$i;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$i */
    public static final class i extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final i f156701c = new i();

        public i() {
            super(3.5d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$j;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$j */
    public static final class j extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final j f156702c = new j();

        public j() {
            super(2.0d, null);
        }
    }

    /* compiled from: LodgingPropertyRatingData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke2/c$k;", "Lke2/c;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke2.c$k */
    public static final class k extends AbstractC40281c {

        /* renamed from: c */
        @NotNull
        public static final k f156703c = new k();

        public k() {
            super(2.5d, null);
        }
    }

    public /* synthetic */ AbstractC40281c(double d14, DefaultConstructorMarker defaultConstructorMarker) {
        this(d14);
    }

    /* renamed from: a, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    public AbstractC40281c(double d14) {
        this.value = d14;
    }
}
