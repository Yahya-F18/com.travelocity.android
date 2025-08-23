package com.expedia.cars.components.oneKey;

import android.content.Context;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBannerKt;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.utils.OneKeyTestingTags;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EnumC47048bv;
import md0.ak2;
import md0.xx1;
import md0.zl2;
import mj2.C52343s;
import mj2.OneKeyBurnSwitchAction;
import mj2.OneKeyMessagingCardAction;
import p658v0.C76975c;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import tl.CarAction;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: CarsOneKeyLoyaltyBanner.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "applyRewards", "Lmd0/zl2;", "pageLocation", "Lmd0/ak2;", "packageType", "Lkotlin/Function1;", "Ltl/a;", "", "carAction", "Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "oneKeyAction", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "CarsOneKeyLoyaltyBanner", "(Landroidx/compose/ui/Modifier;ZLmd0/zl2;Lmd0/ak2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ls72/s;Landroidx/compose/runtime/a;II)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsOneKeyLoyaltyBannerKt {

    /* compiled from: CarsOneKeyLoyaltyBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBannerKt$CarsOneKeyLoyaltyBanner$1 */
    public static final class C135081 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ boolean $applyRewards;
        final /* synthetic */ Function1<CarAction, Unit> $carAction;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<OneKeyEvents, Unit> $oneKeyAction;
        final /* synthetic */ UISPrimePageIdentity $oneKeyLoyaltyBannerPageIdentity;
        final /* synthetic */ ak2 $packageType;
        final /* synthetic */ zl2 $pageLocation;

        /* JADX WARN: Multi-variable type inference failed */
        public C135081(boolean z14, ak2 ak2Var, Modifier modifier, Function1<? super CarAction, Unit> function1, Function1<? super OneKeyEvents, Unit> function12, zl2 zl2Var, UISPrimePageIdentity uISPrimePageIdentity) {
            this.$applyRewards = z14;
            this.$packageType = ak2Var;
            this.$modifier = modifier;
            this.$carAction = function1;
            this.$oneKeyAction = function12;
            this.$pageLocation = zl2Var;
            this.$oneKeyLoyaltyBannerPageIdentity = uISPrimePageIdentity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z14) {
            function1.invoke(new CarAction(z14 ? EnumC47048bv.f188818g : EnumC47048bv.f188807L, null, null));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Function1 function1, Context context, String str) {
            if (str != null) {
                function1.invoke(new OneKeyEvents.OneKeyAction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null), context));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(Function1 function1, Context context, String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            function1.invoke(new OneKeyEvents.OneKeyAction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(uri), null, 2, null), context));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1965267651, i14, -1, "com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBanner.<anonymous> (CarsOneKeyLoyaltyBanner.kt:37)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(Boolean.valueOf(this.$applyRewards));
            ak2 ak2Var = this.$packageType;
            xx1 xx1Var = ak2Var == null ? xx1.f206404h : xx1.f206409m;
            EnumC81214a enumC81214a = EnumC81214a.f335354d;
            EnumC76865f enumC76865f = EnumC76865f.f311913e;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(ak2Var);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(this.$modifier, 0.0f, 1, null), OneKeyTestingTags.CAR_ONE_KEY_LOYALTY_BANNER);
            EnumC68178c enumC68178c = EnumC68178c.f272728e;
            interfaceC3048a.mo12271u(-335915380);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$carAction);
            final Function1<CarAction, Unit> function1 = this.$carAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.oneKey.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsOneKeyLoyaltyBannerKt.C135081.invoke$lambda$1$lambda$0(function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            OneKeyBurnSwitchAction oneKeyBurnSwitchAction = new OneKeyBurnSwitchAction((Function1) objMo12199O);
            interfaceC3048a.mo12271u(-335901129);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$oneKeyAction) | interfaceC3048a.mo12203Q(context);
            final Function1<OneKeyEvents, Unit> function12 = this.$oneKeyAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.oneKey.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsOneKeyLoyaltyBannerKt.C135081.invoke$lambda$4$lambda$3(function12, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function13 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-335888821);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.$oneKeyAction) | interfaceC3048a.mo12203Q(context);
            final Function1<OneKeyEvents, Unit> function14 = this.$oneKeyAction;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.oneKey.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsOneKeyLoyaltyBannerKt.C135081.invoke$lambda$6$lambda$5(function14, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            OneKeyMessagingCardAction oneKeyMessagingCardAction = new OneKeyMessagingCardAction(function13, (Function1) objMo12199O3);
            zl2 zl2Var = this.$pageLocation;
            final Function1<OneKeyEvents, Unit> function15 = this.$oneKeyAction;
            C52343s.m164608b(null, presentM146518b, zl2Var, xx1Var, abstractC46506w0M146519c, null, null, null, null, enumC81214a, enumC76865f, null, false, C76975c.m241308e(1811957843, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBannerKt.CarsOneKeyLoyaltyBanner.1.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1811957843, i15, -1, "com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBanner.<anonymous>.<anonymous> (CarsOneKeyLoyaltyBanner.kt:50)");
                    }
                    function15.invoke(new OneKeyEvents.UpdateOneKeyStatus(false));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), null, null, modifierM15206a, enumC68178c, oneKeyBurnSwitchAction, oneKeyMessagingCardAction, this.$oneKeyLoyaltyBannerPageIdentity, interfaceC3048a, 805306368, (OneKeyBurnSwitchAction.f209540b << 24) | 12585990 | (OneKeyMessagingCardAction.f209596c << 27), UISPrimePageIdentity.f272094d, 55777);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2 A[PHI: r14
  0x00c2: PHI (r14v13 int) = (r14v1 int), (r14v7 int), (r14v8 int) binds: [B:66:0x00c0, B:76:0x00da, B:75:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarsOneKeyLoyaltyBanner(androidx.compose.p019ui.Modifier r16, final boolean r17, @org.jetbrains.annotations.NotNull final md0.zl2 r18, md0.ak2 r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super tl.CarAction, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.components.oneKey.OneKeyEvents, kotlin.Unit> r21, s72.UISPrimePageIdentity r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.oneKey.CarsOneKeyLoyaltyBannerKt.CarsOneKeyLoyaltyBanner(androidx.compose.ui.Modifier, boolean, md0.zl2, md0.ak2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsOneKeyLoyaltyBanner$lambda$0(Modifier modifier, boolean z14, zl2 zl2Var, ak2 ak2Var, Function1 function1, Function1 function12, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarsOneKeyLoyaltyBanner(modifier, z14, zl2Var, ak2Var, function1, function12, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
