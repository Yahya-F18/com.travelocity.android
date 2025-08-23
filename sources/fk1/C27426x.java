package fk1;

import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ge.EgdsButton;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p378kc.AffiliateButton;
import p378kc.AffiliatesToast;
import sb3.EnumC68193r;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateToast.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkc/zs;", "toastMessage", "Lsb3/r;", "toastType", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onPerformAction", "onDismissAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/zs;Lsb3/r;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fk1.x */
/* loaded from: classes18.dex */
public final class C27426x {

    /* compiled from: AffiliateToast.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.common.ui.AffiliateToastKt$ShowToast$3$1$1", m123675f = "AffiliateToast.kt", m123676l = {38}, m123677m = "invokeSuspend")
    /* renamed from: fk1.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f100909d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f100910e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesToast f100911f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f100912g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f100913h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2749h3 c2749h3, AffiliatesToast affiliatesToast, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f100910e = c2749h3;
            this.f100911f = affiliatesToast;
            this.f100912g = function0;
            this.f100913h = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f100910e, this.f100911f, this.f100912g, this.f100913h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar;
            AffiliateButton affiliateButton;
            AffiliateButton.Button button;
            EgdsButton egdsButton;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f100909d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f100910e;
                String text = this.f100911f.getToast().getEgdsToast().getText();
                AffiliatesToast.Button button2 = this.f100911f.getButton();
                String primary = (button2 == null || (affiliateButton = button2.getAffiliateButton()) == null || (button = affiliateButton.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
                this.f100909d = 1;
                aVar = this;
                obj = C2749h3.m10859e(c2749h3, text, primary, null, aVar, 4, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                aVar = this;
            }
            EnumC2754i3 enumC2754i3 = (EnumC2754i3) obj;
            if (enumC2754i3 == EnumC2754i3.ActionPerformed) {
                aVar.f100912g.invoke();
            } else if (enumC2754i3 == EnumC2754i3.Dismissed) {
                aVar.f100913h.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01dc  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81660c(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesToast r21, @org.jetbrains.annotations.NotNull final sb3.EnumC68193r r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fk1.C27426x.m81660c(kc.zs, sb3.r, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m81661d() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m81662e(AffiliatesToast affiliatesToast, EnumC68193r enumC68193r, Modifier modifier, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81660c(affiliatesToast, enumC68193r, modifier, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
