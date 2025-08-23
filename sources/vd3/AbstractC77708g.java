package vd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTabsTextStyle.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0005\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\b\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lvd3/g;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "isCentered", "hasDivier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "isPrimary", "isNaturalWidth", "Lvd3/g$a;", "Lvd3/g$b;", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vd3.g */
/* loaded from: classes8.dex */
public abstract class AbstractC77708g {

    /* renamed from: e */
    public static final int f316982e = 0;

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isCentered;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean hasDivier;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isPrimary;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isNaturalWidth;

    /* compiled from: EGDSTabsTextStyle.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lvd3/g$a;", "Lvd3/g;", "<init>", "()V", "", "g", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "isNaturalWidth", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.g$a */
    public static final class a extends AbstractC77708g {

        /* renamed from: f */
        @NotNull
        public static final a f316987f = new a();

        /* renamed from: g, reason: from kotlin metadata */
        public static final boolean isNaturalWidth = false;

        public a() {
            super(null);
        }

        @Override // vd3.AbstractC77708g
        /* renamed from: c */
        public boolean getIsNaturalWidth() {
            return isNaturalWidth;
        }
    }

    /* compiled from: EGDSTabsTextStyle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lvd3/g$b;", "Lvd3/g;", "<init>", "()V", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.g$b */
    public static final class b extends AbstractC77708g {

        /* renamed from: f */
        @NotNull
        public static final b f316989f = new b();

        public b() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC77708g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a, reason: from getter */
    public boolean getHasDivier() {
        return this.hasDivier;
    }

    /* renamed from: b, reason: from getter */
    public boolean getIsCentered() {
        return this.isCentered;
    }

    /* renamed from: c, reason: from getter */
    public boolean getIsNaturalWidth() {
        return this.isNaturalWidth;
    }

    /* renamed from: d, reason: from getter */
    public boolean getIsPrimary() {
        return this.isPrimary;
    }

    public AbstractC77708g() {
        this.hasDivier = true;
        this.isPrimary = true;
        this.isNaturalWidth = true;
    }
}
