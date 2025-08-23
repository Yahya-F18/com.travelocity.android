package kq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import e20.PackagesSearchFormSelectionItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p197e2.C23846d;
import p724x1.C81407g0;

/* compiled from: PackagesUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u001c\u0010\u000f\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lmd0/ak2;", "", "b", "(Lmd0/ak2;)Z", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "Le20/r;", "e", "(Ljava/util/List;)Lmd0/ak2;", PhoneLaunchActivity.TAG, "(Le20/r;)Lmd0/ak2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/ak2;)Ljava/lang/String;", "shortName", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kq2.d */
/* loaded from: classes2.dex */
public final class C41554d {

    /* compiled from: PackagesUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kq2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f165144a;

        static {
            int[] iArr = new int[ak2.values().length];
            try {
                iArr[ak2.f187879h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ak2.f187880i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ak2.f187878g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ak2.f187882k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f165144a = iArr;
        }
    }

    /* renamed from: a */
    public static final String m130950a(ak2 ak2Var) {
        int i14 = ak2Var == null ? -1 : a.f165144a[ak2Var.ordinal()];
        if (i14 == 1) {
            return "FH";
        }
        if (i14 == 2) {
            return "FHC";
        }
        if (i14 == 3) {
            return "FC";
        }
        if (i14 != 4) {
            return null;
        }
        return PackagesConstants.UDP_PAGE_ID;
    }

    /* renamed from: b */
    public static final boolean m130951b(ak2 ak2Var) {
        return CollectionsKt.m123339k0(C41063f.m123530q(ak2.f187878g, ak2.f187880i, ak2.f187879h), ak2Var);
    }

    /* renamed from: c */
    public static final boolean m130952c(ak2 ak2Var) {
        return CollectionsKt.m123339k0(C41063f.m123530q(ak2.f187879h, ak2.f187880i), ak2Var);
    }

    /* renamed from: d */
    public static final boolean m130953d(ak2 ak2Var) {
        return CollectionsKt.m123339k0(C41063f.m123530q(ak2.f187882k, ak2.f187879h, ak2.f187880i), ak2Var);
    }

    /* renamed from: e */
    public static final ak2 m130954e(@NotNull List<PackagesSearchFormSelectionItem> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((PackagesSearchFormSelectionItem) next).getSelected()) {
                break;
            }
        }
        PackagesSearchFormSelectionItem packagesSearchFormSelectionItem = (PackagesSearchFormSelectionItem) next;
        if (packagesSearchFormSelectionItem != null) {
            return m130955f(packagesSearchFormSelectionItem);
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public static final ak2 m130955f(PackagesSearchFormSelectionItem packagesSearchFormSelectionItem) {
        String value;
        String strM257590a = (packagesSearchFormSelectionItem == null || (value = packagesSearchFormSelectionItem.getValue()) == null) ? null : C81407g0.m257590a(value, C23846d.INSTANCE.m70119a());
        if (strM257590a != null) {
            int iHashCode = strM257590a.hashCode();
            if (iHashCode != 3261) {
                if (iHashCode != 3266) {
                    if (iHashCode != 3323) {
                        if (iHashCode == 101345 && strM257590a.equals("fhc")) {
                            return ak2.f187880i;
                        }
                    } else if (strM257590a.equals("hc")) {
                        return ak2.f187882k;
                    }
                } else if (strM257590a.equals("fh")) {
                    return ak2.f187879h;
                }
            } else if (strM257590a.equals("fc")) {
                return ak2.f187878g;
            }
        }
        return ak2.f187879h;
    }
}
