package com.expediagroup.egds.components.core.composables;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSFontWeightMappings.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/w;", "", "Lc2/d0;", "fontWeight", "<init>", "(Ljava/lang/String;ILc2/d0;)V", "d", "Lc2/d0;", "b", "()Lc2/d0;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.w */
/* loaded from: classes7.dex */
public final class EnumC18466w {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC18466w f58408f;

    /* renamed from: g */
    public static final EnumC18466w f58409g;

    /* renamed from: h */
    public static final EnumC18466w f58410h;

    /* renamed from: i */
    public static final EnumC18466w f58411i;

    /* renamed from: j */
    public static final /* synthetic */ EnumC18466w[] f58412j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f58413k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FontWeight fontWeight;

    /* compiled from: EGDSFontWeightMappings.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/w$a;", "", "<init>", "()V", "", "size", "Lc2/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lc2/d0;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FontWeight m46478a(int size) {
            return size != 300 ? size != 400 ? size != 500 ? size != 700 ? EnumC18466w.f58409g.getFontWeight() : EnumC18466w.f58411i.getFontWeight() : EnumC18466w.f58410h.getFontWeight() : EnumC18466w.f58409g.getFontWeight() : EnumC18466w.f58408f.getFontWeight();
        }

        public Companion() {
        }
    }

    static {
        FontWeight.Companion companion = FontWeight.INSTANCE;
        f58408f = new EnumC18466w("LIGHT", 0, companion.m31076b());
        f58409g = new EnumC18466w("NORMAL", 1, companion.m31078d());
        f58410h = new EnumC18466w("MEDIUM", 2, companion.m31077c());
        f58411i = new EnumC18466w("BOLD", 3, companion.m31075a());
        EnumC18466w[] enumC18466wArrM46476a = m46476a();
        f58412j = enumC18466wArrM46476a;
        f58413k = EnumEntriesKt.m123683a(enumC18466wArrM46476a);
        INSTANCE = new Companion(null);
    }

    public EnumC18466w(String str, int i14, FontWeight fontWeight) {
        this.fontWeight = fontWeight;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC18466w[] m46476a() {
        return new EnumC18466w[]{f58408f, f58409g, f58410h, f58411i};
    }

    public static EnumC18466w valueOf(String str) {
        return (EnumC18466w) Enum.valueOf(EnumC18466w.class, str);
    }

    public static EnumC18466w[] values() {
        return (EnumC18466w[]) f58412j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }
}
