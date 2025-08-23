package jd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableAttributes.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0016\u0019\u001c\u001e\"B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006#"}, m122960d2 = {"Ljd3/f;", "", "Ljd3/g;", "borderStyle", "", "Ljd3/c;", "cellTemplates", "Ljd3/n;", "rowStyle", "", "displayHeaders", "<init>", "(Ljd3/g;Ljava/util/List;Ljd3/n;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/g;", "()Ljd3/g;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljd3/n;", "d", "()Ljd3/n;", "Z", "()Z", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableBorderStyle borderStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CellTemplate> cellTemplates;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableRowStyle rowStyle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean displayHeaders;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EGDSTableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Ljd3/f$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jd3.f$a */
    public static final class a {

        /* renamed from: d */
        public static final a f140087d = new a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

        /* renamed from: e */
        public static final a f140088e = new a("HORIZONTAL", 1);

        /* renamed from: f */
        public static final a f140089f = new a("VERTICAL", 2);

        /* renamed from: g */
        public static final a f140090g = new a("ALL", 3);

        /* renamed from: h */
        public static final /* synthetic */ a[] f140091h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f140092i;

        static {
            a[] aVarArrM109133a = m109133a();
            f140091h = aVarArrM109133a;
            f140092i = EnumEntriesKt.m123683a(aVarArrM109133a);
        }

        public a(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m109133a() {
            return new a[]{f140087d, f140088e, f140089f, f140090g};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f140091h.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EGDSTableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljd3/f$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jd3.f$b */
    public static final class b {

        /* renamed from: d */
        public static final b f140093d = new b("STANDARD", 0);

        /* renamed from: e */
        public static final b f140094e = new b("STRIPED", 1);

        /* renamed from: f */
        public static final /* synthetic */ b[] f140095f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f140096g;

        static {
            b[] bVarArrM109134a = m109134a();
            f140095f = bVarArrM109134a;
            f140096g = EnumEntriesKt.m123683a(bVarArrM109134a);
        }

        public b(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ b[] m109134a() {
            return new b[]{f140093d, f140094e};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f140095f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EGDSTableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ljd3/f$c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jd3.f$c */
    public static final class c {

        /* renamed from: d */
        public static final c f140097d = new c(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

        /* renamed from: e */
        public static final c f140098e = new c("ASC", 1);

        /* renamed from: f */
        public static final c f140099f = new c("DESC", 2);

        /* renamed from: g */
        public static final /* synthetic */ c[] f140100g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f140101h;

        static {
            c[] cVarArrM109135a = m109135a();
            f140100g = cVarArrM109135a;
            f140101h = EnumEntriesKt.m123683a(cVarArrM109135a);
        }

        public c(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ c[] m109135a() {
            return new c[]{f140097d, f140098e, f140099f};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f140100g.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EGDSTableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ljd3/f$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jd3.f$d */
    public static final class d {

        /* renamed from: d */
        public static final d f140102d = new d(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

        /* renamed from: e */
        public static final d f140103e = new d("FIRST", 1);

        /* renamed from: f */
        public static final d f140104f = new d("LAST", 2);

        /* renamed from: g */
        public static final /* synthetic */ d[] f140105g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f140106h;

        static {
            d[] dVarArrM109136a = m109136a();
            f140105g = dVarArrM109136a;
            f140106h = EnumEntriesKt.m123683a(dVarArrM109136a);
        }

        public d(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ d[] m109136a() {
            return new d[]{f140102d, f140103e, f140104f};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f140105g.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EGDSTableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ljd3/f$e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jd3.f$e */
    public static final class e {

        /* renamed from: d */
        public static final e f140107d = new e(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

        /* renamed from: e */
        public static final e f140108e = new e("STANDARD", 1);

        /* renamed from: f */
        public static final e f140109f = new e("CURVED", 2);

        /* renamed from: g */
        public static final /* synthetic */ e[] f140110g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f140111h;

        static {
            e[] eVarArrM109137a = m109137a();
            f140110g = eVarArrM109137a;
            f140111h = EnumEntriesKt.m123683a(eVarArrM109137a);
        }

        public e(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ e[] m109137a() {
            return new e[]{f140107d, f140108e, f140109f};
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) f140110g.clone();
        }
    }

    public EGDSTableAttributes(@NotNull EGDSTableBorderStyle borderStyle, @NotNull List<CellTemplate> cellTemplates, @NotNull EGDSTableRowStyle rowStyle, boolean z14) {
        Intrinsics.checkNotNullParameter(borderStyle, "borderStyle");
        Intrinsics.checkNotNullParameter(cellTemplates, "cellTemplates");
        Intrinsics.checkNotNullParameter(rowStyle, "rowStyle");
        this.borderStyle = borderStyle;
        this.cellTemplates = cellTemplates;
        this.rowStyle = rowStyle;
        this.displayHeaders = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSTableBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    /* renamed from: b */
    public final List<CellTemplate> m109130b() {
        return this.cellTemplates;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getDisplayHeaders() {
        return this.displayHeaders;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EGDSTableRowStyle getRowStyle() {
        return this.rowStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTableAttributes)) {
            return false;
        }
        EGDSTableAttributes eGDSTableAttributes = (EGDSTableAttributes) other;
        return Intrinsics.m123810e(this.borderStyle, eGDSTableAttributes.borderStyle) && Intrinsics.m123810e(this.cellTemplates, eGDSTableAttributes.cellTemplates) && Intrinsics.m123810e(this.rowStyle, eGDSTableAttributes.rowStyle) && this.displayHeaders == eGDSTableAttributes.displayHeaders;
    }

    public int hashCode() {
        return (((((this.borderStyle.hashCode() * 31) + this.cellTemplates.hashCode()) * 31) + this.rowStyle.hashCode()) * 31) + Boolean.hashCode(this.displayHeaders);
    }

    @NotNull
    public String toString() {
        return "EGDSTableAttributes(borderStyle=" + this.borderStyle + ", cellTemplates=" + this.cellTemplates + ", rowStyle=" + this.rowStyle + ", displayHeaders=" + this.displayHeaders + ")";
    }

    public /* synthetic */ EGDSTableAttributes(EGDSTableBorderStyle eGDSTableBorderStyle, List list, EGDSTableRowStyle eGDSTableRowStyle, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSTableBorderStyle, list, eGDSTableRowStyle, (i14 & 8) != 0 ? true : z14);
    }
}
