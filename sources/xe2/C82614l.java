package xe2;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.C7976x0;
import cd2.SponsoredContentLodgingData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;
import qr2.C62978d;
import tj0.ComponentStart;
import z20.BrandResultsListingCarsAdFragment;

/* compiled from: SponsoredContentLazyFetch.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aL\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyState", "Lcd2/x0;", "srpViewModel", "", "isAdjustBannersCausedListDifference", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "lastVisibleIndexOfPropertyList", "", "content", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/LazyListState;Lcd2/x0;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "j", "(Lmd0/u40;Lcd2/x0;ILandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xe2.l */
/* loaded from: classes19.dex */
public final class C82614l {
    /* renamed from: f */
    public static final void m260927f(@NotNull final LazyListState lazyState, @NotNull final C7976x0 srpViewModel, final boolean z14, @NotNull final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(lazyState, "lazyState");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1488070770);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(lazyState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(srpViewModel) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1488070770, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.LastVisibleItemInPropertyList (SponsoredContentLazyFetch.kt:576)");
            }
            interfaceC3048aMo12172C.mo12271u(754753881);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: xe2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C82614l.m260928g(lazyState, z14, srpViewModel);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Integer numM260929h = m260929h((InterfaceC53426d3) objMo12199O);
            if (numM260929h != null) {
                content.invoke(Integer.valueOf(numM260929h.intValue()), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 6) & 112));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xe2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82614l.m260930i(lazyState, srpViewModel, z15, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Integer m260928g(LazyListState lazyListState, boolean z14, C7976x0 c7976x0) {
        int totalItemsCount;
        InterfaceC2204q interfaceC2204qM7718t = lazyListState.m7718t();
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(interfaceC2204qM7718t.mo7673h());
        int i14 = 0;
        int index = interfaceC2135l != null ? interfaceC2135l.getIndex() : 0;
        if (index <= 0) {
            return null;
        }
        if (z14 && (totalItemsCount = interfaceC2204qM7718t.getTotalItemsCount() - c7976x0.m32836P3().size()) > 0) {
            i14 = totalItemsCount;
        }
        return Integer.valueOf(index - i14);
    }

    /* renamed from: h */
    public static final Integer m260929h(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Unit m260930i(LazyListState lazyListState, C7976x0 c7976x0, boolean z14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m260927f(lazyListState, c7976x0, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m260931j(@NotNull final ContextInput context, @NotNull final C7976x0 srpViewModel, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        SponsoredContentLodgingData sponsoredContentLodgingData;
        final int i18 = i14;
        final int i19 = i15;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(srpViewModel, "srpViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2128524435);
        int i24 = (i19 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i19 : i19;
        int i25 = 32;
        if ((i19 & 48) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12268t(srpViewModel) ? 32 : 16;
        }
        if ((i19 & 384) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12283y(i18) ? 256 : 128;
        }
        if ((i24 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2128524435, i24, -1, "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.LazyLoadCarsSponsoredContent (SponsoredContentLazyFetch.kt:604)");
            }
            for (Map.Entry<Integer, SponsoredContentLazyFetchData> entry : srpViewModel.mo32444m3().m260950n().entrySet()) {
                final int iIntValue = entry.getKey().intValue();
                SponsoredContentLazyFetchData value = entry.getValue();
                boolean z14 = value.getSponsoredPrefetchContentIndex() <= i18;
                boolean z15 = srpViewModel.mo32444m3().m260949m().get(Integer.valueOf(iIntValue)) == EnumC82592a.f340907f;
                SnapshotStateMap<String, BrandResultsListingCarsAdFragment> snapshotStateMapMo32447p0 = srpViewModel.mo32447p0();
                SponsoredContentLodgingData sponsoredContentLodgingData2 = value.getSponsoredContentLodgingData();
                boolean z16 = snapshotStateMapMo32447p0.get(sponsoredContentLodgingData2 != null ? sponsoredContentLodgingData2.getSponsoredContentId() : null) == null;
                interfaceC3048aMo12172C.mo12271u(-1386706923);
                if (!z14 || !z16 || z15 || (sponsoredContentLodgingData = value.getSponsoredContentLodgingData()) == null) {
                    i16 = i24;
                    i17 = i25;
                } else {
                    if (sponsoredContentLodgingData.getProductShoppingCriteriaInput() == null) {
                        interfaceC3048aMo12172C.mo12262r();
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                        if (interfaceC53450i2Mo12181F != null) {
                            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xe2.g
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return C82614l.m260933l(context, srpViewModel, i18, i19, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    srpViewModel.m32870g5(new ComponentStart(srpViewModel.mo32444m3().m260954r(), C62978d.m196008e(iIntValue), null, 4, null));
                    String pageName = sponsoredContentLodgingData.getPageName();
                    String str = pageName == null ? "" : pageName;
                    String sponsoredContentId = sponsoredContentLodgingData.getSponsoredContentId();
                    SponsoredContentContextInput sponsoredContentContextInput = new SponsoredContentContextInput(str, sponsoredContentId == null ? "" : sponsoredContentId, null, new AbstractC46506w0.Present(sponsoredContentLodgingData.getVariant()), 4, null);
                    AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(sponsoredContentLodgingData.getProductShoppingCriteriaInput());
                    String sponsoredContentId2 = sponsoredContentLodgingData.getSponsoredContentId();
                    interfaceC3048aMo12172C.mo12271u(975208844);
                    boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(iIntValue) | ((i24 & 112) == i25);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: xe2.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C82614l.m260934m(srpViewModel, iIntValue, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i17 = i25;
                    i16 = i24;
                    C82598d.m260907b(context, sponsoredContentContextInput, presentM146518b, null, null, null, false, null, "SponsoredContentCarBrlContainer", null, srpViewModel, (Function1) objMo12199O, sponsoredContentId2, iIntValue, interfaceC3048aMo12172C, (i24 & 14) | 100663296, (i24 >> 3) & 14, 760);
                }
                interfaceC3048aMo12172C.mo12262r();
                i18 = i14;
                i19 = i15;
                i25 = i17;
                i24 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xe2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82614l.m260932k(context, srpViewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m260932k(ContextInput contextInput, C7976x0 c7976x0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m260931j(contextInput, c7976x0, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m260933l(ContextInput contextInput, C7976x0 c7976x0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m260931j(contextInput, c7976x0, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m260934m(C7976x0 c7976x0, int i14, boolean z14) {
        if (c7976x0.getMesoCarsLazyLoadExperiment().isControl()) {
            return Unit.f159932a;
        }
        c7976x0.mo32444m3().m260949m().put(Integer.valueOf(i14), z14 ? EnumC82592a.f340906e : EnumC82592a.f340907f);
        return Unit.f159932a;
    }
}
