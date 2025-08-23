package com.expediagroup.egds.components.core.composables.flexbox;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import sa3.EGDSRowColumnParentData;
import sa3.EnumC68129b;
import sa3.EnumC68130c;
import sa3.EnumC68131d;
import sa3.EnumC68134g;
import sa3.InterfaceC68132e;
import sa3.OrientationIndependentConstraints;

/* compiled from: EGDSFlexBox.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00062\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aJ\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsa3/d;", ListElement.JSON_PROPERTY_ORIENTATION, "Lsa3/g;", "sizeMode", "Lsa3/c;", "mainAxisAlignment", "Ll2/h;", "mainAxisSpacing", "Lsa3/b;", "crossAxisAlignment", "crossAxisSpacing", "lastLineMainAxisAlignment", "Lkotlin/Function1;", "Lsa3/e;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lsa3/d;Lsa3/g;Lsa3/c;FLsa3/b;FLsa3/c;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/layout/k0;", "d", "(Lsa3/d;Lsa3/g;FFLsa3/c;Lsa3/b;Lsa3/c;)Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/r;", "Lsa3/h;", "g", "(Landroidx/compose/ui/layout/r;)Lsa3/h;", "data", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSFlexBoxKt {

    /* compiled from: EGDSFlexBox.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt$a */
    public static final class C18427a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56750d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68131d f56751e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68134g f56752f;

        /* renamed from: g */
        public final /* synthetic */ EnumC68130c f56753g;

        /* renamed from: h */
        public final /* synthetic */ float f56754h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68129b f56755i;

        /* renamed from: j */
        public final /* synthetic */ float f56756j;

        /* renamed from: k */
        public final /* synthetic */ EnumC68130c f56757k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC68132e, InterfaceC3048a, Integer, Unit> f56758l;

        /* renamed from: m */
        public final /* synthetic */ int f56759m;

        /* renamed from: n */
        public final /* synthetic */ int f56760n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C18427a(Modifier modifier, EnumC68131d enumC68131d, EnumC68134g enumC68134g, EnumC68130c enumC68130c, float f14, EnumC68129b enumC68129b, float f15, EnumC68130c enumC68130c2, Function3<? super InterfaceC68132e, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f56750d = modifier;
            this.f56751e = enumC68131d;
            this.f56752f = enumC68134g;
            this.f56753g = enumC68130c;
            this.f56754h = f14;
            this.f56755i = enumC68129b;
            this.f56756j = f15;
            this.f56757k = enumC68130c2;
            this.f56758l = function3;
            this.f56759m = i14;
            this.f56760n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSFlexBoxKt.m45903a(this.f56750d, this.f56751e, this.f56752f, this.f56753g, this.f56754h, this.f56755i, this.f56756j, this.f56757k, this.f56758l, interfaceC3048a, C53512x1.m167679a(this.f56759m | 1), this.f56760n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45903a(androidx.compose.p019ui.Modifier r20, sa3.EnumC68131d r21, sa3.EnumC68134g r22, sa3.EnumC68130c r23, float r24, sa3.EnumC68129b r25, float r26, sa3.EnumC68130c r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super sa3.InterfaceC68132e, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt.m45903a(androidx.compose.ui.Modifier, sa3.d, sa3.g, sa3.c, float, sa3.b, float, sa3.c, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final InterfaceC3321k0 m45906d(final EnumC68131d enumC68131d, final EnumC68134g enumC68134g, final float f14, final float f15, final EnumC68130c enumC68130c, final EnumC68129b enumC68129b, final EnumC68130c enumC68130c2) {
        return new InterfaceC3321k0() { // from class: com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt$flexBoxMeasurePolicy$1

            /* compiled from: EGDSFlexBox.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt$flexBoxMeasurePolicy$1$a */
            public static final class C18428a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<List<AbstractC3298c1>> f56768d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3327m0 f56769e;

                /* renamed from: f */
                public final /* synthetic */ float f56770f;

                /* renamed from: g */
                public final /* synthetic */ EnumC68130c f56771g;

                /* renamed from: h */
                public final /* synthetic */ EnumC68130c f56772h;

                /* renamed from: i */
                public final /* synthetic */ EnumC68131d f56773i;

                /* renamed from: j */
                public final /* synthetic */ int f56774j;

                /* renamed from: k */
                public final /* synthetic */ EnumC68129b f56775k;

                /* renamed from: l */
                public final /* synthetic */ List<Integer> f56776l;

                /* renamed from: m */
                public final /* synthetic */ List<Integer> f56777m;

                /* compiled from: EGDSFlexBox.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                /* renamed from: com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt$flexBoxMeasurePolicy$1$a$a */
                public /* synthetic */ class a {

                    /* renamed from: a */
                    public static final /* synthetic */ int[] f56778a;

                    static {
                        int[] iArr = new int[EnumC68129b.values().length];
                        try {
                            iArr[EnumC68129b.f272512e.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[EnumC68129b.f272513f.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[EnumC68129b.f272511d.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        f56778a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C18428a(List<List<AbstractC3298c1>> list, InterfaceC3327m0 interfaceC3327m0, float f14, EnumC68130c enumC68130c, EnumC68130c enumC68130c2, EnumC68131d enumC68131d, int i14, EnumC68129b enumC68129b, List<Integer> list2, List<Integer> list3) {
                    super(1);
                    this.f56768d = list;
                    this.f56769e = interfaceC3327m0;
                    this.f56770f = f14;
                    this.f56771g = enumC68130c;
                    this.f56772h = enumC68130c2;
                    this.f56773i = enumC68131d;
                    this.f56774j = i14;
                    this.f56775k = enumC68129b;
                    this.f56776l = list2;
                    this.f56777m = list3;
                }

                /* renamed from: a */
                public final void m45913a(@NotNull AbstractC3298c1.a layout) {
                    int iIntValue;
                    Iterator it;
                    int[] iArr;
                    List<Integer> list;
                    int i14;
                    int i15;
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    List<List<AbstractC3298c1>> list2 = this.f56768d;
                    InterfaceC3327m0 interfaceC3327m0 = this.f56769e;
                    float f14 = this.f56770f;
                    EnumC68130c enumC68130c = this.f56771g;
                    EnumC68130c enumC68130c2 = this.f56772h;
                    EnumC68131d enumC68131d = this.f56773i;
                    int i16 = this.f56774j;
                    EnumC68129b enumC68129b = this.f56775k;
                    List<Integer> list3 = this.f56776l;
                    List<Integer> list4 = this.f56777m;
                    int i17 = 0;
                    for (Object obj : list2) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            C41063f.m123537x();
                        }
                        List list5 = (List) obj;
                        int size = list5.size();
                        int[] iArr2 = new int[size];
                        int i19 = 0;
                        int i24 = 0;
                        while (i24 < size) {
                            List<List<AbstractC3298c1>> list6 = list2;
                            iArr2[i24] = EGDSFlexBoxKt.m45908f((AbstractC3298c1) list5.get(i24), enumC68131d) + (i24 < C41063f.m123529p(list5) ? interfaceC3327m0.mo6757S0(f14) : 0);
                            i24++;
                            list2 = list6;
                        }
                        List<List<AbstractC3298c1>> list7 = list2;
                        C2008g.m arrangement = i17 < C41063f.m123529p(list7) ? enumC68130c.getArrangement() : enumC68130c2.getArrangement();
                        int[] iArr3 = new int[size];
                        for (int i25 = 0; i25 < size; i25++) {
                            iArr3[i25] = 0;
                        }
                        arrangement.mo7443c(interfaceC3327m0, i16, iArr2, iArr3);
                        Iterator it4 = list5.iterator();
                        int i26 = 0;
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            int i27 = i26 + 1;
                            if (i26 < 0) {
                                C41063f.m123537x();
                            }
                            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) next;
                            int i28 = a.f56778a[enumC68129b.ordinal()];
                            if (i28 == 1) {
                                iIntValue = i19;
                            } else if (i28 == 2) {
                                iIntValue = list3.get(i17).intValue() - EGDSFlexBoxKt.m45907e(abstractC3298c1, enumC68131d);
                            } else {
                                if (i28 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                iIntValue = C42765n.m134811k(InterfaceC3070c.INSTANCE.m12802e().mo12797a(C42769r.INSTANCE.m134850a(), C42770s.m134851a(i19, list3.get(i17).intValue() - EGDSFlexBoxKt.m45907e(abstractC3298c1, enumC68131d)), EnumC42771t.Ltr));
                            }
                            if (enumC68131d == EnumC68131d.f272525d) {
                                list = list3;
                                iArr = iArr3;
                                it = it4;
                                i14 = i17;
                                i15 = 0;
                                AbstractC3298c1.a.m14004i(layout, abstractC3298c1, iArr3[i26], list4.get(i17).intValue() + iIntValue, 0.0f, 4, null);
                            } else {
                                it = it4;
                                iArr = iArr3;
                                list = list3;
                                i14 = i17;
                                i15 = 0;
                                AbstractC3298c1.a.m14004i(layout, abstractC3298c1, list4.get(i14).intValue() + iIntValue, iArr[i26], 0.0f, 4, null);
                            }
                            i17 = i14;
                            i26 = i27;
                            list3 = list;
                            iArr3 = iArr;
                            it4 = it;
                            i19 = i15;
                        }
                        i17 = i18;
                        list2 = list7;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m45913a(aVar);
                    return Unit.f159932a;
                }
            }

            /* renamed from: a */
            public static final long m45910a(EnumC68131d enumC68131d2, long j14, int i14) {
                return i14 != 0 ? enumC68131d2 == EnumC68131d.f272525d ? C42753b.m134719d(j14, C41123b.m123969g(i14, C42753b.m134729n(j14)), C41123b.m123974l(i14, C42753b.m134727l(j14)), 0, 0, 12, null) : C42753b.m134719d(j14, 0, 0, C41123b.m123969g(i14, C42753b.m134728m(j14)), C41123b.m123974l(i14, C42753b.m134726k(j14)), 3, null) : j14;
            }

            /* renamed from: b */
            public static final boolean m45911b(List<Pair<AbstractC3298c1, EGDSRowColumnParentData>> list, Ref.IntRef intRef, InterfaceC3327m0 interfaceC3327m0, float f16, OrientationIndependentConstraints orientationIndependentConstraints, int i14) {
                return list.isEmpty() || (intRef.f160326d + interfaceC3327m0.mo6757S0(f16)) + i14 <= orientationIndependentConstraints.getMainAxisMax();
            }

            /* renamed from: g */
            public static final void m45912g(List<Integer> list, Ref.IntRef intRef, OrientationIndependentConstraints orientationIndependentConstraints, Ref.IntRef intRef2, List<Integer> list2, Ref.IntRef intRef3, List<Float> list3, Ref.FloatRef floatRef, Ref.IntRef intRef4, List<List<Pair<AbstractC3298c1, EGDSRowColumnParentData>>> list4, List<Pair<AbstractC3298c1, EGDSRowColumnParentData>> list5) {
                list.add(intRef.f160326d, Integer.valueOf(orientationIndependentConstraints.getMainAxisMax() - intRef2.f160326d));
                list2.add(intRef.f160326d, Integer.valueOf(intRef3.f160326d));
                list3.add(intRef.f160326d, Float.valueOf(floatRef.f160325d));
                int iMax = Math.max(intRef4.f160326d, intRef2.f160326d);
                intRef4.f160326d = iMax;
                if (intRef3.f160326d > 0) {
                    intRef4.f160326d = Math.max(iMax, orientationIndependentConstraints.getMainAxisMax());
                }
                list4.add(intRef.f160326d, CollectionsKt.m123352q1(list5));
                list5.clear();
                intRef2.f160326d = 0;
                floatRef.f160325d = 0.0f;
                intRef3.f160326d = 0;
                intRef.f160326d++;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x00d5  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x010f  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0120  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0132  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x013c A[SYNTHETIC] */
            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            @org.jetbrains.annotations.NotNull
            /* renamed from: c */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public androidx.compose.p019ui.layout.InterfaceC3324l0 mo6306c(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.layout.InterfaceC3327m0 r35, @org.jetbrains.annotations.NotNull java.util.List<? extends androidx.compose.p019ui.layout.InterfaceC3318j0> r36, long r37) {
                /*
                    Method dump skipped, instructions count: 741
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt$flexBoxMeasurePolicy$1.mo6306c(androidx.compose.ui.layout.m0, java.util.List, long):androidx.compose.ui.layout.l0");
            }
        };
    }

    /* renamed from: e */
    public static final int m45907e(AbstractC3298c1 abstractC3298c1, EnumC68131d enumC68131d) {
        return enumC68131d == EnumC68131d.f272525d ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    /* renamed from: f */
    public static final int m45908f(AbstractC3298c1 abstractC3298c1, EnumC68131d enumC68131d) {
        return enumC68131d == EnumC68131d.f272525d ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }

    @NotNull
    /* renamed from: g */
    public static final EGDSRowColumnParentData m45909g(@NotNull InterfaceC3338r interfaceC3338r) {
        Intrinsics.checkNotNullParameter(interfaceC3338r, "<this>");
        Object parentData = interfaceC3338r.getParentData();
        EGDSRowColumnParentData eGDSRowColumnParentData = parentData instanceof EGDSRowColumnParentData ? (EGDSRowColumnParentData) parentData : null;
        return eGDSRowColumnParentData == null ? new EGDSRowColumnParentData(0.0f, 0.0f, 3, null) : eGDSRowColumnParentData;
    }
}
