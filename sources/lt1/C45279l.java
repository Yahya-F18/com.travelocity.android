package lt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;

/* compiled from: TextStyleExtension.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\t\u001a\u00020\b*\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/um0;", "Lmd3/a;", "defaultTextStyle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/um0;Lmd3/a;)Lmd3/a;", "", "", "isFirstParagraph", "Lcom/expediagroup/egds/components/core/composables/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Z)Lcom/expediagroup/egds/components/core/composables/z0;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt1.l */
/* loaded from: classes18.dex */
public final class C45279l {

    /* compiled from: TextStyleExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt1.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f181981a;

        static {
            int[] iArr = new int[um0.values().length];
            try {
                iArr[um0.f202300g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[um0.f202301h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[um0.f202302i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[um0.f202303j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[um0.f202304k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[um0.f202305l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[um0.f202306m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f181981a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EGDSTypographyAttributes m142998a(@NotNull String str, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        C33519j.Companion companion = C33519j.INSTANCE;
        return new EGDSTypographyAttributes(str, null, z14, null, C33519j.m99518h(companion.m99525a()), companion.m99525a(), 10, null);
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSTypographyAttributes m142999b(String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m142998a(str, z14);
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC52073a m143000c(@NotNull um0 um0Var, @NotNull AbstractC52073a defaultTextStyle) {
        Intrinsics.checkNotNullParameter(um0Var, "<this>");
        Intrinsics.checkNotNullParameter(defaultTextStyle, "defaultTextStyle");
        switch (a.f181981a[um0Var.ordinal()]) {
            case 1:
                return new AbstractC52073a.i(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 2:
                return new AbstractC52073a.h(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 3:
                return new AbstractC52073a.g(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 4:
                return new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 5:
                return new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 6:
                return new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 7:
                return new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
            default:
                return defaultTextStyle;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC52073a m143001d(um0 um0Var, AbstractC52073a abstractC52073a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC52073a = new AbstractC52073a.c(null, null, 0, null, 15, null);
        }
        return m143000c(um0Var, abstractC52073a);
    }
}
