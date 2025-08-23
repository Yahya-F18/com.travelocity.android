package oc2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.tokens.C18518c;
import com.google.accompanist.flowlayout.FlowKt;
import ge.EgdsLocalizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import oc2.C57280h;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import q10.EGDSBasicOptionFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerStepInputFragment;
import s72.C68042r;
import sb3.Option;
import tz2.InterfaceC74590v;

/* compiled from: LodgingTravelerChildStepInput.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\u001a_\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014\u001ac\u0010\u001f\u001a\u00020\n2\u001a\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0017`\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0016j\b\u0012\u0004\u0012\u00020\u0010`\u00182\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0093\u0001\u0010$\u001a\u00020\n2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0016j\b\u0012\u0004\u0012\u00020\u0010`\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\u001a\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0017`\u00182\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0016j\b\u0012\u0004\u0012\u00020\u0012`\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0003¢\u0006\u0004\b$\u0010%\u001aA\u0010'\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00042\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001aH\u0000¢\u0006\u0004\b'\u0010(\u001a3\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001a2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lq10/d0;", "children", "Landroidx/compose/ui/Modifier;", "modifier", "", "minChildrenLimit", "maxChildrenLimit", "", "incrementEnabledUntilMax", "Lkotlin/Function1;", "", "onChildrenChange", "Lge/b5;", "travelerNote", PhoneLaunchActivity.TAG, "(Lq10/d0;Landroidx/compose/ui/Modifier;IIZLkotlin/jvm/functions/Function1;Lge/b5;Landroidx/compose/runtime/a;II)V", "Lq10/d0$b;", "ageTemplate", "", "j", "(Lq10/d0$b;)Ljava/lang/String;", "k", "Ljava/util/ArrayList;", "Lsb3/t;", "Lkotlin/collections/ArrayList;", "selectedAges", "", "Lq10/d0$a;", "childrenAgesList", "ages", "childCountValue", "m", "(Ljava/util/ArrayList;Lq10/d0$b;Ljava/util/List;Ljava/util/ArrayList;I)V", UrlParamsAndKeys.optionsParam, "selectedAgesError", "agesSourceOfTruth", "d", "(Ljava/util/ArrayList;Ljava/util/List;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lq10/d0;Ljava/util/ArrayList;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "value", "i", "(Lq10/d0;ILjava/util/List;Ljava/util/List;)Lq10/d0;", "l", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oc2.h */
/* loaded from: classes19.dex */
public final class C57280h {

    /* compiled from: LodgingTravelerChildStepInput.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oc2.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ArrayList<EGDSTravelerChildrenFragment.AgeTemplate> f227337d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTravelerChildrenFragment f227338e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTravelerChildrenFragment.Age> f227339f;

        /* renamed from: g */
        public final /* synthetic */ ArrayList<Option> f227340g;

        /* renamed from: h */
        public final /* synthetic */ ArrayList<String> f227341h;

        /* renamed from: i */
        public final /* synthetic */ Function1<EGDSTravelerChildrenFragment, Unit> f227342i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ArrayList<EGDSTravelerChildrenFragment.AgeTemplate> arrayList, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, List<EGDSTravelerChildrenFragment.Age> list, ArrayList<Option> arrayList2, ArrayList<String> arrayList3, Function1<? super EGDSTravelerChildrenFragment, Unit> function1) {
            this.f227337d = arrayList;
            this.f227338e = eGDSTravelerChildrenFragment;
            this.f227339f = list;
            this.f227340g = arrayList2;
            this.f227341h = arrayList3;
            this.f227342i = function1;
        }

        /* renamed from: h */
        public static final Unit m178591h(ArrayList arrayList, int i14, ArrayList arrayList2, Function1 function1, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, Option option) {
            Intrinsics.checkNotNullParameter(option, "option");
            arrayList.set(i14, option);
            arrayList2.set(i14, "");
            function1.invoke(C57280h.m178585i(eGDSTravelerChildrenFragment, arrayList.size(), arrayList2, arrayList));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m178592g(InterfaceC3048a interfaceC3048a, int i14) {
            List listM123527n;
            int i15;
            List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            int i16 = 2;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(932934450, i14, -1, "com.eg.shareduicomponents.lodging.fields.travelers.stepinput.ChildAgeGrid.<anonymous> (LodgingTravelerChildStepInput.kt:239)");
            }
            int size = this.f227337d.size();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = this.f227338e.getCount().getEGDSTravelerStepInputFragment();
            int i17 = 0;
            int iMax = Math.max(size, eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getValue() : 0);
            final int i18 = 0;
            while (i18 < iMax) {
                interfaceC3048a2.mo12271u(1302956639);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, i16, null);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a2.mo12262r();
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = this.f227339f.get(i18).getEGDSTravelerChildAgeSelectFragment();
                String label = eGDSTravelerChildAgeSelectFragment != null ? eGDSTravelerChildAgeSelectFragment.getLabel() : null;
                if (label == null) {
                    label = "";
                }
                String str = label;
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment2 = this.f227339f.get(i18).getEGDSTravelerChildAgeSelectFragment();
                if (eGDSTravelerChildAgeSelectFragment2 == null || (listM192924e = eGDSTravelerChildAgeSelectFragment2.m192924e()) == null) {
                    listM123527n = null;
                } else {
                    listM123527n = new ArrayList();
                    Iterator<T> it = listM192924e.iterator();
                    while (it.hasNext()) {
                        EGDSBasicOptionFragment eGDSBasicOptionFragment = ((EGDSTravelerChildAgeSelectFragment.Option) it.next()).getEGDSBasicOptionFragment();
                        Option option = eGDSBasicOptionFragment != null ? new Option(eGDSBasicOptionFragment.getLabel(), eGDSBasicOptionFragment.getValue()) : null;
                        if (option != null) {
                            listM123527n.add(option);
                        }
                    }
                }
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
                List list = listM123527n;
                Option option2 = this.f227340g.get(i18);
                Option option3 = Intrinsics.m123810e(option2 != null ? option2.getLabel() : null, "-1") ? null : this.f227340g.get(i18);
                interfaceC3048a2.mo12271u(1302978251);
                int i19 = i18 % 2;
                float fM134762p = i19 == 0 ? C42759h.m134762p(i17) : C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b);
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1302980683);
                float fM48517z5 = i19 == 0 ? C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b) : C42759h.m134762p(i17);
                interfaceC3048a2.mo12262r();
                String str2 = this.f227341h.get(i18);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                String str3 = str2;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7572g(Modifier.INSTANCE, 0.4999999f), fM134762p, 0.0f, fM48517z5, 0.0f, 10, null), "TravelerChildrenSelectInput");
                interfaceC3048a2.mo12271u(1302987635);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(this.f227340g) | interfaceC3048a2.mo12283y(i18) | interfaceC3048a2.mo12203Q(this.f227341h) | interfaceC3048a2.mo12268t(this.f227342i) | interfaceC3048a2.mo12203Q(this.f227338e);
                final ArrayList<Option> arrayList = this.f227340g;
                final ArrayList<String> arrayList2 = this.f227341h;
                final Function1<EGDSTravelerChildrenFragment, Unit> function1 = this.f227342i;
                final EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = this.f227338e;
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function12 = new Function1() { // from class: oc2.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C57280h.a.m178591h(arrayList, i18, arrayList2, function1, eGDSTravelerChildrenFragment, (Option) obj);
                        }
                    };
                    i15 = i18;
                    interfaceC3048a2.mo12187I(function12);
                    objMo12199O2 = function12;
                } else {
                    i15 = i18;
                }
                interfaceC3048a2.mo12262r();
                C75354a.m236218b(list, option3, (Function1) objMo12199O2, interfaceC53449i1, modifierM15206a, null, str, null, null, true, str3, false, false, null, interfaceC3048a2, 805309440, 0, 14752);
                i18 = i15 + 1;
                interfaceC3048a2 = interfaceC3048a;
                i17 = i17;
                iMax = iMax;
                i16 = 2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m178592g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m178580d(final ArrayList<EGDSTravelerChildrenFragment.AgeTemplate> arrayList, final List<Option> list, final ArrayList<Option> arrayList2, final Function1<? super EGDSTravelerChildrenFragment, Unit> function1, final EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, final ArrayList<String> arrayList3, final List<EGDSTravelerChildrenFragment.Age> list2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2106679240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(arrayList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(arrayList2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(eGDSTravelerChildrenFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(arrayList3) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599171 & i15) == 599170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2106679240, i15, -1, "com.eg.shareduicomponents.lodging.fields.travelers.stepinput.ChildAgeGrid (LodgingTravelerChildStepInput.kt:236)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            FlowKt.m49506c(null, null, null, 0.0f, null, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), null, C76975c.m241308e(932934450, true, new a(arrayList, eGDSTravelerChildrenFragment, list2, arrayList2, arrayList3, function1), interfaceC3048aMo12172C, 54), interfaceC3048a2, 12582912, 95);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oc2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57280h.m178581e(arrayList, list, arrayList2, function1, eGDSTravelerChildrenFragment, arrayList3, list2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m178581e(ArrayList arrayList, List list, ArrayList arrayList2, Function1 function1, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, ArrayList arrayList3, List list2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178580d(arrayList, list, arrayList2, function1, eGDSTravelerChildrenFragment, arrayList3, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178582f(@org.jetbrains.annotations.NotNull final q10.EGDSTravelerChildrenFragment r40, androidx.compose.p019ui.Modifier r41, int r42, int r43, boolean r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super q10.EGDSTravelerChildrenFragment, kotlin.Unit> r45, ge.EgdsLocalizedText r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oc2.C57280h.m178582f(q10.d0, androidx.compose.ui.Modifier, int, int, boolean, kotlin.jvm.functions.Function1, ge.b5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m178583g(Ref.IntRef intRef, InterfaceC74590v interfaceC74590v, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, ArrayList arrayList, EGDSTravelerChildrenFragment.AgeTemplate ageTemplate, ArrayList arrayList2, ArrayList arrayList3, Function1 function1, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, int i14, int i15) {
        if (intRef.f160326d == i15) {
            return Unit.f159932a;
        }
        intRef.f160326d = i15;
        if (i15 > i14) {
            C68042r.m213549l(interfaceC74590v, eGDSTravelerStepInputFragment.getIncreaseAnalytics().getClientSideAnalytics());
            arrayList.add(new Option(m178587k(ageTemplate), m178586j(ageTemplate)));
            arrayList3.add(ageTemplate);
            arrayList2.add("");
        } else {
            C68042r.m213549l(interfaceC74590v, eGDSTravelerStepInputFragment.getDecreaseAnalytics().getClientSideAnalytics());
            C41068k.m123554O(arrayList3);
            C41068k.m123554O(arrayList);
            C41068k.m123554O(arrayList2);
        }
        function1.invoke(m178585i(eGDSTravelerChildrenFragment, i15, arrayList2, arrayList));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m178584h(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, Modifier modifier, int i14, int i15, boolean z14, Function1 function1, EgdsLocalizedText egdsLocalizedText, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m178582f(eGDSTravelerChildrenFragment, modifier, i14, i15, z14, function1, egdsLocalizedText, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: i */
    public static final EGDSTravelerChildrenFragment m178585i(@NotNull EGDSTravelerChildrenFragment children, int i14, @NotNull List<String> selectedAgesError, @NotNull List<Option> selectedAges) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment;
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(selectedAgesError, "selectedAgesError");
        Intrinsics.checkNotNullParameter(selectedAges, "selectedAges");
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2 = children.getCount().getEGDSTravelerStepInputFragment();
        List<EGDSTravelerChildrenFragment.Age> listM178588l = m178588l(selectedAges, selectedAgesError);
        if (eGDSTravelerStepInputFragment2 != null) {
            String decreaseText = eGDSTravelerStepInputFragment2.getDecreaseText();
            String increaseText = eGDSTravelerStepInputFragment2.getIncreaseText();
            String key = eGDSTravelerStepInputFragment2.getKey();
            String label = eGDSTravelerStepInputFragment2.getLabel();
            Integer max = eGDSTravelerStepInputFragment2.getMax();
            Integer min = eGDSTravelerStepInputFragment2.getMin();
            int step = eGDSTravelerStepInputFragment2.getStep();
            String subLabel = eGDSTravelerStepInputFragment2.getSubLabel();
            eGDSTravelerStepInputFragment = new EGDSTravelerStepInputFragment(eGDSTravelerStepInputFragment2.getDecreaseAnalytics(), decreaseText, eGDSTravelerStepInputFragment2.getDecreaseTextTemplate(), eGDSTravelerStepInputFragment2.getEgdsElementId(), eGDSTravelerStepInputFragment2.getIncreaseAnalytics(), increaseText, eGDSTravelerStepInputFragment2.getIncreaseTextTemplate(), key, label, max, min, step, subLabel, i14);
        } else {
            eGDSTravelerStepInputFragment = null;
        }
        return new EGDSTravelerChildrenFragment(children.getAgeTemplate(), listM178588l, new EGDSTravelerChildrenFragment.Count("", eGDSTravelerStepInputFragment));
    }

    /* renamed from: j */
    public static final String m178586j(EGDSTravelerChildrenFragment.AgeTemplate ageTemplate) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ageTemplate.getEGDSTravelerChildAgeSelectFragment();
        Object obj = null;
        if (eGDSTravelerChildAgeSelectFragment != null && (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) != null) {
            Iterator<T> it = listM192924e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EGDSBasicOptionFragment eGDSBasicOptionFragment = ((EGDSTravelerChildAgeSelectFragment.Option) next).getEGDSBasicOptionFragment();
                if (Intrinsics.m123810e(eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null, "0")) {
                    obj = next;
                    break;
                }
            }
            obj = (EGDSTravelerChildAgeSelectFragment.Option) obj;
        }
        return obj != null ? "0" : "default";
    }

    /* renamed from: k */
    public static final String m178587k(EGDSTravelerChildrenFragment.AgeTemplate ageTemplate) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ageTemplate.getEGDSTravelerChildAgeSelectFragment();
        Object obj = null;
        if (eGDSTravelerChildAgeSelectFragment != null && (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) != null) {
            Iterator<T> it = listM192924e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EGDSBasicOptionFragment eGDSBasicOptionFragment = ((EGDSTravelerChildAgeSelectFragment.Option) next).getEGDSBasicOptionFragment();
                if (Intrinsics.m123810e(eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null, "0")) {
                    obj = next;
                    break;
                }
            }
            obj = (EGDSTravelerChildAgeSelectFragment.Option) obj;
        }
        return obj != null ? "0" : "-1";
    }

    /* renamed from: l */
    public static final List<EGDSTravelerChildrenFragment.Age> m178588l(List<Option> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Option option = (Option) obj;
            if (option != null) {
                arrayList.add(new EGDSTravelerChildrenFragment.Age("", new EGDSTravelerChildAgeSelectFragment(false, list2.get(i14), "", C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(option.getLabel(), Boolean.TRUE, option.getIdentifier(), null))), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", null))));
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: m */
    public static final void m178589m(ArrayList<Option> arrayList, EGDSTravelerChildrenFragment.AgeTemplate ageTemplate, List<EGDSTravelerChildrenFragment.Age> list, ArrayList<EGDSTravelerChildrenFragment.AgeTemplate> arrayList2, int i14) {
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        Object next;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        Iterator it = CollectionsKt.m123336i1(list, i14).iterator();
        while (it.hasNext()) {
            EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
            Option option = null;
            if (eGDSTravelerChildAgeSelectFragment != null && (listM192924e = eGDSTravelerChildAgeSelectFragment.m192924e()) != null) {
                Iterator<T> it4 = listM192924e.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    EGDSBasicOptionFragment eGDSBasicOptionFragment2 = ((EGDSTravelerChildAgeSelectFragment.Option) next).getEGDSBasicOptionFragment();
                    if (eGDSBasicOptionFragment2 != null ? Intrinsics.m123810e(eGDSBasicOptionFragment2.getSelected(), Boolean.TRUE) : false) {
                        break;
                    }
                }
                EGDSTravelerChildAgeSelectFragment.Option option2 = (EGDSTravelerChildAgeSelectFragment.Option) next;
                if (option2 != null && (eGDSBasicOptionFragment = option2.getEGDSBasicOptionFragment()) != null) {
                    option = new Option(eGDSBasicOptionFragment.getLabel(), eGDSBasicOptionFragment.getValue());
                }
            }
            if (option != null) {
                arrayList.add(option);
            } else {
                arrayList.add(new Option("-1", "default"));
            }
            if (ageTemplate != null) {
                arrayList2.add(ageTemplate);
            }
        }
    }
}
