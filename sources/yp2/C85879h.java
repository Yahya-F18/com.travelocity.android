package yp2;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.TemplateModel;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import l10.EGDSInputValidationFragment;
import l10.EGDSSearchPlaybackFragment;
import l10.EGDSTravelersInputValidationFragment;
import l10.SearchToolsCompositeLocalizedTextModel;
import l10.SearchToolsEgdsCompositeLocalizedText;
import l10.SearchToolsEgdsLocalizedText;
import md0.kl0;
import md0.kr2;
import md0.nr0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import q10.EgdsSearchFormTravelersField;

/* compiled from: SearchFormTravelersFieldUtils.kt */
@Metadata(m122959d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\f*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a'\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\f*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u000f\u001a'\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\f*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u000f\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0010*\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0010*\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0015\u0010\u001b\u001a\u00020\u001a*\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010 \u001a\u0004\u0018\u00010\u001e*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010\"\u001a\u0004\u0018\u00010\u001d*\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001d\u0010%\u001a\u00020\u001d*\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b%\u0010&\u001a/\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010*\b\u0012\u0004\u0012\u00020\u001e0\u00102\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010H\u0000¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010,\u001a\u0004\u0018\u00010\u0002*\u00020*2\u0006\u0010+\u001a\u00020\rH\u0000¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010/\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b/\u00100\u001a+\u00105\u001a\u0004\u0018\u00010\u00022\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u001aH\u0002¢\u0006\u0004\b5\u00106\u001a#\u00108\u001a\u0004\u0018\u00010\u00022\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109\u001a\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010<\u001a\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010?\u001a!\u0010C\u001a\u0004\u0018\u00010\u00022\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\rH\u0002¢\u0006\u0004\bC\u0010D\"\u001c\u0010H\u001a\u0004\u0018\u00010E*\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G\"\u001c\u0010L\u001a\u0004\u0018\u00010I*\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u001c\u00107\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N\"\u001c\u00103\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P\"\u001c\u0010=\u001a\u0004\u0018\u00010Q*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u001c\u0010W\u001a\u0004\u0018\u00010T*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V\"\u001c\u0010[\u001a\u0004\u0018\u00010T*\u0004\u0018\u00010X8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z\"\u001c\u0010_\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\\8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^\"\u001c\u0010_\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010`8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\"\u001c\u0010d\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010`8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bc\u0010b\"\u001a\u0010h\u001a\u0004\u0018\u00010e*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g\"\u001a\u0010j\u001a\u0004\u0018\u00010e*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bi\u0010g\"\u001a\u0010h\u001a\u0004\u0018\u00010e*\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l\"\u001a\u0010j\u001a\u0004\u0018\u00010e*\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010l\"\u001a\u0010q\u001a\u0004\u0018\u00010n*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p\"\u001a\u0010s\u001a\u0004\u0018\u00010n*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\br\u0010p\"\u001a\u0010u\u001a\u0004\u0018\u00010n*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010p\"\u001a\u0010y\u001a\u0004\u0018\u00010v*\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bw\u0010x\"\u001a\u0010|\u001a\u0004\u0018\u00010\\*\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{\"\u001a\u0010\u007f\u001a\u0004\u0018\u00010`*\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~\"\u001c\u0010\u0081\u0001\u001a\u0004\u0018\u00010`*\u00020\u001e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010~\"\u001c\u0010s\u001a\u0004\u0018\u00010n*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u001c\u0010u\u001a\u0004\u0018\u00010n*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0083\u0001\"\u001c\u0010y\u001a\u0004\u0018\u00010v*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u001c\u0010|\u001a\u0004\u0018\u00010\\*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u001c\u0010\u007f\u001a\u0004\u0018\u00010`*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u001d\u0010\u0081\u0001\u001a\u0004\u0018\u00010`*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008a\u0001\"\u001d\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0019*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"#\u0010j\u001a\u0004\u0018\u00010e*\t\u0012\u0005\u0012\u00030\u008f\u00010\u00108@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0092\u0001"}, m122960d2 = {"Lq10/k1;", "field", "", "g", "(Lq10/k1;)Ljava/lang/String;", "oldTravelersField", "Lq10/s;", "newRoomsTravelerSelector", "Lq10/i;", "newBasicTravelerSelector", "R", "(Lq10/k1;Lq10/s;Lq10/i;)Lq10/k1;", "", "", "G", "(Lq10/k1;)Ljava/util/Map;", "", "H", "I", "J", "Lq10/d0$a;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lq10/i0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/kl0;", "", "S", "(Lmd0/kl0;)Z", "Lq10/i$c;", "Lq10/s$d;", "base", "W", "(Lq10/i$c;Lq10/s$d;)Lq10/s$d;", "V", "(Lq10/s$d;Lq10/i$c;)Lq10/i$c;", "newTravelers", "U", "(Lq10/i$c;Lq10/i$c;)Lq10/i$c;", "newRooms", "T", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lq10/n0;", "roomIndex", "K", "(Lq10/n0;I)Ljava/lang/String;", "Lq10/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/z;)Ljava/lang/Integer;", "Lq10/k1$b;", "labelTemplate", "basicTravelerSelector", "isPetsChecked", "e", "(Lq10/k1$b;Lq10/i;Z)Ljava/lang/String;", "roomsTravelerSelector", PhoneLaunchActivity.TAG, "(Lq10/k1$b;Lq10/s;)Ljava/lang/String;", "travelersSelector", "P", "(Lq10/i;)I", "travelerSelector", "Q", "(Lq10/s;)I", "Ll10/y1;", "model", "num", "d", "(Ll10/y1;I)Ljava/lang/String;", "Lge/t1;", "k", "(Lq10/k1$b;)Lge/t1;", "cardinalLocalizedText", "Ll10/c2;", "p", "(Lq10/k1$b;)Ll10/c2;", "compositeLocalizedText", "L", "(Lq10/k1;)Lq10/s;", "j", "(Lq10/k1;)Lq10/i;", "Lq10/o$b;", "O", "(Lq10/k1;)Lq10/o$b;", "Lke/l;", "E", "(Lq10/k1;)Lke/l;", "openFormAnalytics", "Ll10/v0;", "o", "(Ll10/v0;)Lke/l;", "closePlaybackAnalytics", "Lq10/d0;", "M", "(Lq10/d0;)Ljava/lang/Integer;", "totalCount", "Lq10/i0;", "N", "(Lq10/i0;)Ljava/lang/Integer;", "D", "maxCount", "Lq10/f;", "q", "(Lq10/d0$a;)Lq10/f;", "firstOption", "t", "firstSelectedOption", "r", "(Lq10/i0$a;)Lq10/f;", "u", "Ll10/n1;", "l", "(Lq10/s;)Ll10/n1;", "childAgeValidation", "A", "manyInfantInSeatValidation", "C", "manyInfantOnLapValidation", "Lq10/w0;", "i", "(Lq10/s$d;)Lq10/w0;", "adults", "n", "(Lq10/s$d;)Lq10/d0;", "children", "w", "(Lq10/s$d;)Lq10/i0;", "infantsInSeat", "y", "infantsOnLap", "z", "(Lq10/i;)Ll10/n1;", "B", "h", "(Lq10/i;)Lq10/w0;", "m", "(Lq10/i;)Lq10/d0;", Defaults.ABLY_VERSION_PARAM, "(Lq10/i;)Lq10/i0;", "x", "F", "(Lq10/i;)Lmd0/kl0;", "petsState", "Lq10/z$b;", "s", "(Ljava/util/List;)Lq10/f;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yp2.h */
/* loaded from: classes2.dex */
public final class C85879h {
    /* renamed from: A */
    public static final EGDSTravelersInputValidationFragment m269629A(@NotNull EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        Intrinsics.checkNotNullParameter(eGDSRoomsTravelerSelectorFragment, "<this>");
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j = eGDSRoomsTravelerSelectorFragment.m192850j();
        if (listM192850j != null) {
            Iterator<T> it = listM192850j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment != null ? eGDSTravelersInputValidationFragment.getType() : null) == nr0.f196548h) {
                    break;
                }
            }
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: B */
    public static final EGDSTravelersInputValidationFragment m269630B(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = eGDSBasicTravelerSelectorFragment.m192693i();
        if (listM192693i != null) {
            Iterator<T> it = listM192693i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment != null ? eGDSTravelersInputValidationFragment.getType() : null) == nr0.f196549i) {
                    break;
                }
            }
            EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: C */
    public static final EGDSTravelersInputValidationFragment m269631C(@NotNull EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        Intrinsics.checkNotNullParameter(eGDSRoomsTravelerSelectorFragment, "<this>");
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j = eGDSRoomsTravelerSelectorFragment.m192850j();
        if (listM192850j != null) {
            Iterator<T> it = listM192850j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment != null ? eGDSTravelersInputValidationFragment.getType() : null) == nr0.f196549i) {
                    break;
                }
            }
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: D */
    public static final Integer m269632D(EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        if (eGDSTravelerInfantFragment == null || (count = eGDSTravelerInfantFragment.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return null;
        }
        return eGDSTravelerStepInputFragment.getMax();
    }

    /* renamed from: E */
    public static final ClientSideAnalytics m269633E(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.Analytics analytics;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (analytics = eGDSOpenTravelerSelectorActionFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: F */
    public static final kl0 m269634F(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Pets pets;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (pets = eGDSTravelersFragment.getPets()) == null || (eGDSBasicCheckBoxFragment = pets.getEGDSBasicCheckBoxFragment()) == null) {
            return null;
        }
        return eGDSBasicCheckBoxFragment.getState();
    }

    @NotNull
    /* renamed from: G */
    public static final Map<Integer, Integer> m269635G(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM269640L = m269640L(egdsSearchFormTravelersField);
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j = m269661j(egdsSearchFormTravelersField);
        if (eGDSRoomsTravelerSelectorFragmentM269640L != null) {
            int i14 = 0;
            for (Object obj : eGDSRoomsTravelerSelectorFragmentM269640L.m192848h()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                Integer numValueOf = Integer.valueOf(i15);
                EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM269660i = m269660i((EGDSRoomsTravelerSelectorFragment.Room) obj);
                linkedHashMap.put(numValueOf, Integer.valueOf(eGDSTravelerStepInputFragmentM269660i != null ? eGDSTravelerStepInputFragmentM269660i.getValue() : 0));
                i14 = i15;
            }
        } else if (eGDSBasicTravelerSelectorFragmentM269661j != null) {
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM269659h = m269659h(eGDSBasicTravelerSelectorFragmentM269661j);
            linkedHashMap.put(1, Integer.valueOf(eGDSTravelerStepInputFragmentM269659h != null ? eGDSTravelerStepInputFragmentM269659h.getValue() : 0));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: H */
    public static final Map<Integer, List<Integer>> m269636H(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM269640L = m269640L(egdsSearchFormTravelersField);
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j = m269661j(egdsSearchFormTravelersField);
        if (eGDSRoomsTravelerSelectorFragmentM269640L != null) {
            int i14 = 0;
            for (Object obj : eGDSRoomsTravelerSelectorFragmentM269640L.m192848h()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                Integer numValueOf = Integer.valueOf(i15);
                EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM269665n = m269665n((EGDSRoomsTravelerSelectorFragment.Room) obj);
                linkedHashMap.put(numValueOf, m269653b(eGDSTravelerChildrenFragmentM269665n != null ? eGDSTravelerChildrenFragmentM269665n.m192645d() : null));
                i14 = i15;
            }
        } else if (eGDSBasicTravelerSelectorFragmentM269661j != null) {
            EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM269664m = m269664m(eGDSBasicTravelerSelectorFragmentM269661j);
            linkedHashMap.put(1, m269653b(eGDSTravelerChildrenFragmentM269664m != null ? eGDSTravelerChildrenFragmentM269664m.m192645d() : null));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: I */
    public static final Map<Integer, List<Integer>> m269637I(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM269640L = m269640L(egdsSearchFormTravelersField);
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j = m269661j(egdsSearchFormTravelersField);
        if (eGDSRoomsTravelerSelectorFragmentM269640L != null) {
            int i14 = 0;
            for (Object obj : eGDSRoomsTravelerSelectorFragmentM269640L.m192848h()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                Integer numValueOf = Integer.valueOf(i15);
                EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269674w = m269674w((EGDSRoomsTravelerSelectorFragment.Room) obj);
                linkedHashMap.put(numValueOf, m269654c(eGDSTravelerInfantFragmentM269674w != null ? eGDSTravelerInfantFragmentM269674w.m192707d() : null));
                i14 = i15;
            }
        } else if (eGDSBasicTravelerSelectorFragmentM269661j != null) {
            EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269673v = m269673v(eGDSBasicTravelerSelectorFragmentM269661j);
            linkedHashMap.put(1, m269654c(eGDSTravelerInfantFragmentM269673v != null ? eGDSTravelerInfantFragmentM269673v.m192707d() : null));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: J */
    public static final Map<Integer, List<Integer>> m269638J(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM269640L = m269640L(egdsSearchFormTravelersField);
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j = m269661j(egdsSearchFormTravelersField);
        if (eGDSRoomsTravelerSelectorFragmentM269640L != null) {
            int i14 = 0;
            for (Object obj : eGDSRoomsTravelerSelectorFragmentM269640L.m192848h()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                Integer numValueOf = Integer.valueOf(i15);
                EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269676y = m269676y((EGDSRoomsTravelerSelectorFragment.Room) obj);
                linkedHashMap.put(numValueOf, m269654c(eGDSTravelerInfantFragmentM269676y != null ? eGDSTravelerInfantFragmentM269676y.m192707d() : null));
                i14 = i15;
            }
        } else if (eGDSBasicTravelerSelectorFragmentM269661j != null) {
            EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269675x = m269675x(eGDSBasicTravelerSelectorFragmentM269661j);
            linkedHashMap.put(1, m269654c(eGDSTravelerInfantFragmentM269675x != null ? eGDSTravelerInfantFragmentM269675x.m192707d() : null));
        }
        return linkedHashMap;
    }

    /* renamed from: K */
    public static final String m269639K(@NotNull EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, int i14) {
        String template;
        Intrinsics.checkNotNullParameter(eGDSTravelerSelectorRoomFragment, "<this>");
        EgdsBasicLocalizedText egdsBasicLocalizedText = eGDSTravelerSelectorRoomFragment.getLabel().getEgdsLocalizedText().getEgdsBasicLocalizedText();
        if (egdsBasicLocalizedText == null || (template = egdsBasicLocalizedText.getTemplate()) == null) {
            return null;
        }
        return C41405k.m130407J(template, "${roomNumber}", String.valueOf(i14 + 1), false, 4, null);
    }

    /* renamed from: L */
    public static final EGDSRoomsTravelerSelectorFragment m269640L(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSRoomsTravelerSelectorFragment();
    }

    /* renamed from: M */
    public static final Integer m269641M(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
        EGDSTravelerChildrenFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        if (eGDSTravelerChildrenFragment == null || (count = eGDSTravelerChildrenFragment.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return null;
        }
        return Integer.valueOf(eGDSTravelerStepInputFragment.getValue());
    }

    /* renamed from: N */
    public static final Integer m269642N(EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        if (eGDSTravelerInfantFragment == null || (count = eGDSTravelerInfantFragment.getCount()) == null || (eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment()) == null) {
            return null;
        }
        return Integer.valueOf(eGDSTravelerStepInputFragment.getValue());
    }

    /* renamed from: O */
    public static final EGDSOpenTravelerSelectorActionFragment.TravelerSelector m269643O(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null) {
            return null;
        }
        return eGDSOpenTravelerSelectorActionFragment.getTravelerSelector();
    }

    /* renamed from: P */
    public static final int m269644P(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM269659h = m269659h(eGDSBasicTravelerSelectorFragment);
        int iM269599g = C85872a.m269599g(eGDSTravelerStepInputFragmentM269659h != null ? Integer.valueOf(eGDSTravelerStepInputFragmentM269659h.getValue()) : null);
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM269664m = m269664m(eGDSBasicTravelerSelectorFragment);
        int iM269599g2 = C85872a.m269599g(eGDSTravelerChildrenFragmentM269664m != null ? m269641M(eGDSTravelerChildrenFragmentM269664m) : null);
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269673v = m269673v(eGDSBasicTravelerSelectorFragment);
        int iM269599g3 = C85872a.m269599g(eGDSTravelerInfantFragmentM269673v != null ? m269642N(eGDSTravelerInfantFragmentM269673v) : null);
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM269675x = m269675x(eGDSBasicTravelerSelectorFragment);
        return iM269599g + iM269599g2 + iM269599g3 + C85872a.m269599g(eGDSTravelerInfantFragmentM269675x != null ? m269642N(eGDSTravelerInfantFragmentM269675x) : null);
    }

    /* renamed from: Q */
    public static final int m269645Q(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment) {
        Iterator<T> it = eGDSRoomsTravelerSelectorFragment.m192848h().iterator();
        int iM269599g = 0;
        while (it.hasNext()) {
            EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = ((EGDSRoomsTravelerSelectorFragment.Room) it.next()).getEGDSTravelerSelectorRoomFragment();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerSelectorRoomFragment.getAdults().getEGDSTravelerStepInputFragment();
            int value = iM269599g + (eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getValue() : 0) + C85872a.m269599g(m269641M(eGDSTravelerSelectorRoomFragment.getChildren().getEGDSTravelerChildrenFragment()));
            EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = eGDSTravelerSelectorRoomFragment.getInfantsInSeat();
            EGDSTravelerInfantFragment eGDSTravelerInfantFragment = null;
            int iM269599g2 = value + C85872a.m269599g(m269642N(infantsInSeat != null ? infantsInSeat.getEGDSTravelerInfantFragment() : null));
            EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = eGDSTravelerSelectorRoomFragment.getInfantsOnLap();
            if (infantsOnLap != null) {
                eGDSTravelerInfantFragment = infantsOnLap.getEGDSTravelerInfantFragment();
            }
            iM269599g = iM269599g2 + C85872a.m269599g(m269642N(eGDSTravelerInfantFragment));
        }
        return iM269599g;
    }

    /* renamed from: R */
    public static final EgdsSearchFormTravelersField m269646R(EgdsSearchFormTravelersField egdsSearchFormTravelersField, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        if (egdsSearchFormTravelersField == null) {
            return null;
        }
        EgdsSearchFormTravelersField.Action action = egdsSearchFormTravelersField.getAction();
        if (action == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null) {
            return egdsSearchFormTravelersField;
        }
        EgdsSearchFormTravelersField egdsSearchFormTravelersFieldM192729b = EgdsSearchFormTravelersField.m192729b(egdsSearchFormTravelersField, EgdsSearchFormTravelersField.Action.m192744b(action, null, EGDSOpenTravelerSelectorActionFragment.m192805b(eGDSOpenTravelerSelectorActionFragment, null, EGDSOpenTravelerSelectorActionFragment.TravelerSelector.m192811b(eGDSOpenTravelerSelectorActionFragment.getTravelerSelector(), null, eGDSRoomsTravelerSelectorFragment, eGDSBasicTravelerSelectorFragment, 1, null), 1, null), 1, null), null, null, null, null, null, null, null, null, false, null, null, null, 8190, null);
        return EgdsSearchFormTravelersField.m192729b(egdsSearchFormTravelersFieldM192729b, null, null, null, null, null, null, null, null, null, false, null, null, m269658g(egdsSearchFormTravelersFieldM192729b), 4095, null);
    }

    /* renamed from: S */
    public static final boolean m269647S(kl0 kl0Var) {
        return kl0Var == kl0.f194392g;
    }

    @NotNull
    /* renamed from: T */
    public static final List<EGDSRoomsTravelerSelectorFragment.Room> m269648T(@NotNull List<EGDSRoomsTravelerSelectorFragment.Room> list, List<EGDSRoomsTravelerSelectorFragment.Room> list2) {
        EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment;
        EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list2 == null) {
            return list;
        }
        EGDSRoomsTravelerSelectorFragment.Room room = (EGDSRoomsTravelerSelectorFragment.Room) CollectionsKt.m123365x0(list2, 0);
        boolean z14 = (room != null ? m269674w(room) : null) != null;
        boolean z15 = (room != null ? m269676y(room) : null) != null;
        EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = (room == null || (eGDSTravelerSelectorRoomFragment2 = room.getEGDSTravelerSelectorRoomFragment()) == null) ? null : eGDSTravelerSelectorRoomFragment2.getInfantsInSeat();
        EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = (room == null || (eGDSTravelerSelectorRoomFragment = room.getEGDSTravelerSelectorRoomFragment()) == null) ? null : eGDSTravelerSelectorRoomFragment.getInfantsOnLap();
        List<EGDSRoomsTravelerSelectorFragment.Room> list3 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
        for (EGDSRoomsTravelerSelectorFragment.Room room2 : list3) {
            arrayList.add(EGDSRoomsTravelerSelectorFragment.Room.m192857b(room2, null, EGDSTravelerSelectorRoomFragment.m192772b(room2.getEGDSTravelerSelectorRoomFragment(), null, null, z14 ? m269674w(room2) != null ? room2.getEGDSTravelerSelectorRoomFragment().getInfantsInSeat() : infantsInSeat : null, z15 ? m269676y(room2) != null ? room2.getEGDSTravelerSelectorRoomFragment().getInfantsOnLap() : infantsOnLap : null, null, null, null, 115, null), 1, null));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: U */
    public static final EGDSBasicTravelerSelectorFragment.Travelers m269649U(@NotNull EGDSBasicTravelerSelectorFragment.Travelers travelers, EGDSBasicTravelerSelectorFragment.Travelers travelers2) {
        EGDSTravelersFragment.Children children;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat;
        EGDSTravelersFragment.InfantsOnLap infantsOnLap;
        EGDSTravelersFragment.Pets pets;
        Intrinsics.checkNotNullParameter(travelers, "<this>");
        EGDSTravelersFragment eGDSTravelersFragment = travelers2 != null ? travelers2.getEGDSTravelersFragment() : null;
        EGDSTravelersFragment eGDSTravelersFragment2 = travelers.getEGDSTravelersFragment();
        if ((eGDSTravelersFragment != null ? eGDSTravelersFragment.getChildren() : null) != null) {
            EGDSTravelersFragment.Children children2 = eGDSTravelersFragment2.getChildren();
            if (children2 == null) {
                children2 = eGDSTravelersFragment.getChildren();
            }
            children = children2;
        } else {
            children = null;
        }
        if ((eGDSTravelersFragment != null ? eGDSTravelersFragment.getInfantsInSeat() : null) != null) {
            EGDSTravelersFragment.InfantsInSeat infantsInSeat2 = eGDSTravelersFragment2.getInfantsInSeat();
            if (infantsInSeat2 == null) {
                infantsInSeat2 = eGDSTravelersFragment.getInfantsInSeat();
            }
            infantsInSeat = infantsInSeat2;
        } else {
            infantsInSeat = null;
        }
        if ((eGDSTravelersFragment != null ? eGDSTravelersFragment.getInfantsOnLap() : null) != null) {
            EGDSTravelersFragment.InfantsOnLap infantsOnLap2 = eGDSTravelersFragment2.getInfantsOnLap();
            if (infantsOnLap2 == null) {
                infantsOnLap2 = eGDSTravelersFragment.getInfantsOnLap();
            }
            infantsOnLap = infantsOnLap2;
        } else {
            infantsOnLap = null;
        }
        if ((eGDSTravelersFragment != null ? eGDSTravelersFragment.getPets() : null) != null) {
            EGDSTravelersFragment.Pets pets2 = eGDSTravelersFragment2.getPets();
            if (pets2 == null) {
                pets2 = eGDSTravelersFragment.getPets();
            }
            pets = pets2;
        } else {
            pets = null;
        }
        return EGDSBasicTravelerSelectorFragment.Travelers.m192698b(travelers, null, EGDSTravelersFragment.m192612b(eGDSTravelersFragment2, null, children, infantsInSeat, infantsOnLap, pets, null, 33, null), 1, null);
    }

    /* renamed from: V */
    public static final EGDSBasicTravelerSelectorFragment.Travelers m269650V(@NotNull EGDSRoomsTravelerSelectorFragment.Room room, EGDSBasicTravelerSelectorFragment.Travelers travelers) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        if (travelers == null) {
            return null;
        }
        EGDSTravelersFragment eGDSTravelersFragment = travelers.getEGDSTravelersFragment();
        EGDSTravelersFragment.Adults adultsM192620b = EGDSTravelersFragment.Adults.m192620b(travelers.getEGDSTravelersFragment().getAdults(), null, m269660i(room), 1, null);
        EGDSTravelersFragment.Children children = travelers.getEGDSTravelersFragment().getChildren();
        EGDSTravelersFragment.Children childrenM192624b = children != null ? EGDSTravelersFragment.Children.m192624b(children, null, m269665n(room), 1, null) : null;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat = travelers.getEGDSTravelersFragment().getInfantsInSeat();
        EGDSTravelersFragment.InfantsInSeat infantsInSeatM192628b = infantsInSeat != null ? EGDSTravelersFragment.InfantsInSeat.m192628b(infantsInSeat, null, m269674w(room), 1, null) : null;
        EGDSTravelersFragment.InfantsOnLap infantsOnLap = travelers.getEGDSTravelersFragment().getInfantsOnLap();
        return EGDSBasicTravelerSelectorFragment.Travelers.m192698b(travelers, null, EGDSTravelersFragment.m192612b(eGDSTravelersFragment, adultsM192620b, childrenM192624b, infantsInSeatM192628b, infantsOnLap != null ? EGDSTravelersFragment.InfantsOnLap.m192632b(infantsOnLap, null, m269676y(room), 1, null) : null, null, null, 48, null), 1, null);
    }

    /* renamed from: W */
    public static final EGDSRoomsTravelerSelectorFragment.Room m269651W(@NotNull EGDSBasicTravelerSelectorFragment.Travelers travelers, EGDSRoomsTravelerSelectorFragment.Room room) {
        EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeatM192789b;
        EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLapM192793b;
        Intrinsics.checkNotNullParameter(travelers, "<this>");
        if (room == null) {
            return null;
        }
        EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = room.getEGDSTravelerSelectorRoomFragment();
        EGDSTravelerSelectorRoomFragment.Adults adultsM192781b = EGDSTravelerSelectorRoomFragment.Adults.m192781b(room.getEGDSTravelerSelectorRoomFragment().getAdults(), null, travelers.getEGDSTravelersFragment().getAdults().getEGDSTravelerStepInputFragment(), 1, null);
        EGDSTravelerSelectorRoomFragment.Children children = room.getEGDSTravelerSelectorRoomFragment().getChildren();
        EGDSTravelersFragment.Children children2 = travelers.getEGDSTravelersFragment().getChildren();
        EGDSTravelerSelectorRoomFragment.Children childrenM192785b = EGDSTravelerSelectorRoomFragment.Children.m192785b(children, null, children2 != null ? children2.getEGDSTravelerChildrenFragment() : null, 1, null);
        EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = room.getEGDSTravelerSelectorRoomFragment().getInfantsInSeat();
        if (infantsInSeat != null) {
            EGDSTravelersFragment.InfantsInSeat infantsInSeat2 = travelers.getEGDSTravelersFragment().getInfantsInSeat();
            infantsInSeatM192789b = EGDSTravelerSelectorRoomFragment.InfantsInSeat.m192789b(infantsInSeat, null, infantsInSeat2 != null ? infantsInSeat2.getEGDSTravelerInfantFragment() : null, 1, null);
        } else {
            infantsInSeatM192789b = null;
        }
        EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = room.getEGDSTravelerSelectorRoomFragment().getInfantsOnLap();
        if (infantsOnLap != null) {
            EGDSTravelersFragment.InfantsOnLap infantsOnLap2 = travelers.getEGDSTravelersFragment().getInfantsOnLap();
            infantsOnLapM192793b = EGDSTravelerSelectorRoomFragment.InfantsOnLap.m192793b(infantsOnLap, null, infantsOnLap2 != null ? infantsOnLap2.getEGDSTravelerInfantFragment() : null, 1, null);
        } else {
            infantsOnLapM192793b = null;
        }
        return EGDSRoomsTravelerSelectorFragment.Room.m192857b(room, null, EGDSTravelerSelectorRoomFragment.m192772b(eGDSTravelerSelectorRoomFragment, adultsM192781b, childrenM192785b, infantsInSeatM192789b, infantsOnLapM192793b, null, null, null, 112, null), 1, null);
    }

    /* renamed from: a */
    public static final Integer m269652a(EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        Object next;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        String value;
        if (eGDSTravelerChildAgeSelectFragment != null && (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) != null) {
            Iterator<T> it = listM192924e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSBasicOptionFragment eGDSBasicOptionFragment2 = ((EGDSTravelerChildAgeSelectFragment.Option) next).getEGDSBasicOptionFragment();
                if (eGDSBasicOptionFragment2 != null ? Intrinsics.m123810e(eGDSBasicOptionFragment2.getSelected(), Boolean.TRUE) : false) {
                    break;
                }
            }
            EGDSTravelerChildAgeSelectFragment.Option option = (EGDSTravelerChildAgeSelectFragment.Option) next;
            if (option != null && (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) != null && (value = eGDSBasicOptionFragment.getValue()) != null) {
                return StringsKt.toIntOrNull(value);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final List<Integer> m269653b(List<EGDSTravelerChildrenFragment.Age> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<EGDSTravelerChildrenFragment.Age> it = list.iterator();
            while (it.hasNext()) {
                Integer numM269652a = m269652a(it.next().getEGDSTravelerChildAgeSelectFragment());
                if (numM269652a != null) {
                    arrayList.add(Integer.valueOf(numM269652a.intValue()));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final List<Integer> m269654c(List<EGDSTravelerInfantFragment.Age> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<EGDSTravelerInfantFragment.Age> it = list.iterator();
            while (it.hasNext()) {
                Integer numM269652a = m269652a(it.next().getEGDSTravelerChildAgeSelectFragment());
                if (numM269652a != null) {
                    arrayList.add(Integer.valueOf(numM269652a.intValue()));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final String m269655d(SearchToolsCompositeLocalizedTextModel searchToolsCompositeLocalizedTextModel, int i14) {
        TemplateModel templateModel;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText = searchToolsCompositeLocalizedTextModel.getModels().getEgdsCardinalLocalizedText();
        String key = null;
        if (egdsCardinalLocalizedText == null) {
            return null;
        }
        String strM269605b = C85874c.m269605b(egdsCardinalLocalizedText.m88236e(), kr2.f194518h);
        if (strM269605b == null) {
            strM269605b = "";
        }
        String strM269605b2 = C85874c.m269605b(egdsCardinalLocalizedText.m88236e(), C85874c.m269606c(i14));
        String str = strM269605b2 == null ? strM269605b : strM269605b2;
        EgdsCardinalLocalizedText.Model model = (EgdsCardinalLocalizedText.Model) CollectionsKt.firstOrNull(egdsCardinalLocalizedText.m88234c());
        if (model != null && (templateModel = model.getTemplateModel()) != null) {
            key = templateModel.getKey();
        }
        return C41405k.m130407J(str, "${" + key + "}", String.valueOf(i14), false, 4, null);
    }

    /* renamed from: e */
    public static final String m269656e(EgdsSearchFormTravelersField.LabelTemplate labelTemplate, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, boolean z14) {
        String key;
        TemplateModel templateModel;
        int iM269644P = m269644P(eGDSBasicTravelerSelectorFragment);
        EgdsCardinalLocalizedText egdsCardinalLocalizedTextM269662k = m269662k(labelTemplate);
        if (egdsCardinalLocalizedTextM269662k == null) {
            return null;
        }
        String strM269605b = C85874c.m269605b(egdsCardinalLocalizedTextM269662k.m88236e(), C85874c.m269606c(iM269644P));
        List<EgdsCardinalLocalizedText.SecondaryTemplate> listM88235d = egdsCardinalLocalizedTextM269662k.m88235d();
        String strM269604a = listM88235d != null ? C85874c.m269604a(listM88235d, C85874c.m269606c(iM269644P)) : null;
        String str = (!z14 || strM269604a == null || strM269604a.length() == 0) ? strM269605b : strM269604a;
        EgdsCardinalLocalizedText.Model model = (EgdsCardinalLocalizedText.Model) CollectionsKt.firstOrNull(egdsCardinalLocalizedTextM269662k.m88234c());
        if (model == null || (templateModel = model.getTemplateModel()) == null || (key = templateModel.getKey()) == null) {
            key = AppsFlyerConstants.TRAVELER_COUNT;
        }
        if (str == null) {
            return null;
        }
        return C41405k.m130407J(str, "${" + key + "}", String.valueOf(iM269644P), false, 4, null);
    }

    /* renamed from: f */
    public static final String m269657f(EgdsSearchFormTravelersField.LabelTemplate labelTemplate, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment) {
        Object next;
        SearchToolsCompositeLocalizedTextModel searchToolsCompositeLocalizedTextModel;
        Object next2;
        SearchToolsCompositeLocalizedTextModel searchToolsCompositeLocalizedTextModel2;
        SearchToolsEgdsCompositeLocalizedText searchToolsEgdsCompositeLocalizedTextM269667p = m269667p(labelTemplate);
        if (searchToolsEgdsCompositeLocalizedTextM269667p == null) {
            return null;
        }
        int size = eGDSRoomsTravelerSelectorFragment.m192848h().size();
        Iterator<T> it = searchToolsEgdsCompositeLocalizedTextM269667p.m134350b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((SearchToolsEgdsCompositeLocalizedText.Model) next).getSearchToolsCompositeLocalizedTextModel().getKey(), ShareLogConstants.ROOMS)) {
                break;
            }
        }
        SearchToolsEgdsCompositeLocalizedText.Model model = (SearchToolsEgdsCompositeLocalizedText.Model) next;
        if (model != null && (searchToolsCompositeLocalizedTextModel = model.getSearchToolsCompositeLocalizedTextModel()) != null) {
            String strM269655d = m269655d(searchToolsCompositeLocalizedTextModel, size);
            String str = strM269655d == null ? "" : strM269655d;
            int iM269645Q = m269645Q(eGDSRoomsTravelerSelectorFragment);
            Iterator<T> it4 = searchToolsEgdsCompositeLocalizedTextM269667p.m134350b().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (Intrinsics.m123810e(((SearchToolsEgdsCompositeLocalizedText.Model) next2).getSearchToolsCompositeLocalizedTextModel().getKey(), "travelers")) {
                    break;
                }
            }
            SearchToolsEgdsCompositeLocalizedText.Model model2 = (SearchToolsEgdsCompositeLocalizedText.Model) next2;
            if (model2 != null && (searchToolsCompositeLocalizedTextModel2 = model2.getSearchToolsCompositeLocalizedTextModel()) != null) {
                String strM269655d2 = m269655d(searchToolsCompositeLocalizedTextModel2, iM269645Q);
                String str2 = strM269655d2 == null ? "" : strM269655d2;
                return C41405k.m130407J(C41405k.m130407J(searchToolsEgdsCompositeLocalizedTextM269667p.getTemplate(), "${" + searchToolsCompositeLocalizedTextModel2.getKey() + "}", str2, false, 4, null), "${" + searchToolsCompositeLocalizedTextModel.getKey() + "}", str, false, 4, null);
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final String m269658g(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        if (egdsSearchFormTravelersField == null) {
            return null;
        }
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM269640L = m269640L(egdsSearchFormTravelersField);
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j = m269661j(egdsSearchFormTravelersField);
        if (eGDSRoomsTravelerSelectorFragmentM269640L != null) {
            return m269657f(egdsSearchFormTravelersField.getLabelTemplate(), eGDSRoomsTravelerSelectorFragmentM269640L);
        }
        if (eGDSBasicTravelerSelectorFragmentM269661j == null) {
            return null;
        }
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate = egdsSearchFormTravelersField.getLabelTemplate();
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j2 = m269661j(egdsSearchFormTravelersField);
        return m269656e(labelTemplate, eGDSBasicTravelerSelectorFragmentM269661j, m269647S(eGDSBasicTravelerSelectorFragmentM269661j2 != null ? m269634F(eGDSBasicTravelerSelectorFragmentM269661j2) : null));
    }

    /* renamed from: h */
    public static final EGDSTravelerStepInputFragment m269659h(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Adults adults;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (adults = eGDSTravelersFragment.getAdults()) == null) {
            return null;
        }
        return adults.getEGDSTravelerStepInputFragment();
    }

    /* renamed from: i */
    public static final EGDSTravelerStepInputFragment m269660i(@NotNull EGDSRoomsTravelerSelectorFragment.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        return room.getEGDSTravelerSelectorRoomFragment().getAdults().getEGDSTravelerStepInputFragment();
    }

    /* renamed from: j */
    public static final EGDSBasicTravelerSelectorFragment m269661j(EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSBasicTravelerSelectorFragment();
    }

    /* renamed from: k */
    public static final EgdsCardinalLocalizedText m269662k(EgdsSearchFormTravelersField.LabelTemplate labelTemplate) {
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;
        if (labelTemplate == null || (searchToolsEgdsLocalizedText = labelTemplate.getSearchToolsEgdsLocalizedText()) == null) {
            return null;
        }
        return searchToolsEgdsLocalizedText.getEgdsCardinalLocalizedText();
    }

    /* renamed from: l */
    public static final EGDSTravelersInputValidationFragment m269663l(@NotNull EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        Intrinsics.checkNotNullParameter(eGDSRoomsTravelerSelectorFragment, "<this>");
        List<EGDSRoomsTravelerSelectorFragment.Validation> listM192850j = eGDSRoomsTravelerSelectorFragment.m192850j();
        if (listM192850j != null) {
            Iterator<T> it = listM192850j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = ((EGDSRoomsTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment != null ? eGDSTravelersInputValidationFragment.getType() : null) == nr0.f196547g) {
                    break;
                }
            }
            EGDSRoomsTravelerSelectorFragment.Validation validation = (EGDSRoomsTravelerSelectorFragment.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: m */
    public static final EGDSTravelerChildrenFragment m269664m(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.Children children;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (children = eGDSTravelersFragment.getChildren()) == null) {
            return null;
        }
        return children.getEGDSTravelerChildrenFragment();
    }

    /* renamed from: n */
    public static final EGDSTravelerChildrenFragment m269665n(@NotNull EGDSRoomsTravelerSelectorFragment.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        return room.getEGDSTravelerSelectorRoomFragment().getChildren().getEGDSTravelerChildrenFragment();
    }

    /* renamed from: o */
    public static final ClientSideAnalytics m269666o(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment) {
        EGDSSearchPlaybackFragment.HideButton hideButton;
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        if (eGDSSearchPlaybackFragment == null || (hideButton = eGDSSearchPlaybackFragment.getHideButton()) == null || (egdsButton = hideButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: p */
    public static final SearchToolsEgdsCompositeLocalizedText m269667p(EgdsSearchFormTravelersField.LabelTemplate labelTemplate) {
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;
        if (labelTemplate == null || (searchToolsEgdsLocalizedText = labelTemplate.getSearchToolsEgdsLocalizedText()) == null) {
            return null;
        }
        return searchToolsEgdsLocalizedText.getSearchToolsEgdsCompositeLocalizedText();
    }

    /* renamed from: q */
    public static final EGDSBasicOptionFragment m269668q(@NotNull EGDSTravelerChildrenFragment.Age age) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        Intrinsics.checkNotNullParameter(age, "<this>");
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = age.getEGDSTravelerChildAgeSelectFragment();
        if (eGDSTravelerChildAgeSelectFragment == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null || (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e, 0)) == null) {
            return null;
        }
        return option.getEGDSBasicOptionFragment();
    }

    /* renamed from: r */
    public static final EGDSBasicOptionFragment m269669r(@NotNull EGDSTravelerInfantFragment.Age age) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment.Option option;
        Intrinsics.checkNotNullParameter(age, "<this>");
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = age.getEGDSTravelerChildAgeSelectFragment();
        if (eGDSTravelerChildAgeSelectFragment == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null || (option = (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123365x0(listM192924e, 0)) == null) {
            return null;
        }
        return option.getEGDSBasicOptionFragment();
    }

    /* renamed from: s */
    public static final EGDSBasicOptionFragment m269670s(@NotNull List<EGDSTravelerChildAgeSelectFragment.Option> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EGDSBasicOptionFragment eGDSBasicOptionFragment = ((EGDSTravelerChildAgeSelectFragment.Option) next).getEGDSBasicOptionFragment();
            if (eGDSBasicOptionFragment != null ? Intrinsics.m123810e(eGDSBasicOptionFragment.getSelected(), Boolean.TRUE) : false) {
                break;
            }
        }
        EGDSTravelerChildAgeSelectFragment.Option option = (EGDSTravelerChildAgeSelectFragment.Option) next;
        if (option != null) {
            return option.getEGDSBasicOptionFragment();
        }
        return null;
    }

    /* renamed from: t */
    public static final EGDSBasicOptionFragment m269671t(@NotNull EGDSTravelerChildrenFragment.Age age) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        Intrinsics.checkNotNullParameter(age, "<this>");
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = age.getEGDSTravelerChildAgeSelectFragment();
        if (eGDSTravelerChildAgeSelectFragment == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null) {
            return null;
        }
        return m269670s(listM192924e);
    }

    /* renamed from: u */
    public static final EGDSBasicOptionFragment m269672u(@NotNull EGDSTravelerInfantFragment.Age age) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        Intrinsics.checkNotNullParameter(age, "<this>");
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = age.getEGDSTravelerChildAgeSelectFragment();
        if (eGDSTravelerChildAgeSelectFragment == null || (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) == null) {
            return null;
        }
        return m269670s(listM192924e);
    }

    /* renamed from: v */
    public static final EGDSTravelerInfantFragment m269673v(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (infantsInSeat = eGDSTravelersFragment.getInfantsInSeat()) == null) {
            return null;
        }
        return infantsInSeat.getEGDSTravelerInfantFragment();
    }

    /* renamed from: w */
    public static final EGDSTravelerInfantFragment m269674w(@NotNull EGDSRoomsTravelerSelectorFragment.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = room.getEGDSTravelerSelectorRoomFragment().getInfantsInSeat();
        if (infantsInSeat != null) {
            return infantsInSeat.getEGDSTravelerInfantFragment();
        }
        return null;
    }

    /* renamed from: x */
    public static final EGDSTravelerInfantFragment m269675x(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        EGDSTravelersFragment eGDSTravelersFragment;
        EGDSTravelersFragment.InfantsOnLap infantsOnLap;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        EGDSBasicTravelerSelectorFragment.Travelers travelers = eGDSBasicTravelerSelectorFragment.getTravelers();
        if (travelers == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null || (infantsOnLap = eGDSTravelersFragment.getInfantsOnLap()) == null) {
            return null;
        }
        return infantsOnLap.getEGDSTravelerInfantFragment();
    }

    /* renamed from: y */
    public static final EGDSTravelerInfantFragment m269676y(@NotNull EGDSRoomsTravelerSelectorFragment.Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = room.getEGDSTravelerSelectorRoomFragment().getInfantsOnLap();
        if (infantsOnLap != null) {
            return infantsOnLap.getEGDSTravelerInfantFragment();
        }
        return null;
    }

    /* renamed from: z */
    public static final EGDSTravelersInputValidationFragment m269677z(@NotNull EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        Intrinsics.checkNotNullParameter(eGDSBasicTravelerSelectorFragment, "<this>");
        List<EGDSBasicTravelerSelectorFragment.Validation> listM192693i = eGDSBasicTravelerSelectorFragment.m192693i();
        if (listM192693i != null) {
            Iterator<T> it = listM192693i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment = ((EGDSBasicTravelerSelectorFragment.Validation) next).getEGDSInputValidationFragment().getEGDSTravelersInputValidationFragment();
                if ((eGDSTravelersInputValidationFragment != null ? eGDSTravelersInputValidationFragment.getType() : null) == nr0.f196548h) {
                    break;
                }
            }
            EGDSBasicTravelerSelectorFragment.Validation validation = (EGDSBasicTravelerSelectorFragment.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSTravelersInputValidationFragment();
            }
        }
        return null;
    }
}
