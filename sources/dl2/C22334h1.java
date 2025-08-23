package dl2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsLoyaltyBadge;
import io.ably.lib.transport.Defaults;
import iq1.C35322c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopoverGridSection;
import p587rx.PricePresentationAdditionalInformationDialog;
import p658v0.C76975c;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68038n;
import tz2.AbstractC74583o;
import x12.C81455a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: PriceDetailsSection.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u009a\u0001\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a¤\u0001\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00022#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aC\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010#\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010'\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010%H\u0007¢\u0006\u0004\b'\u0010(\u001aA\u0010,\u001a\u00020\u000f2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0003¢\u0006\u0004\b,\u0010-\u001a/\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020*2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002¢\u0006\u0004\b/\u00100\u001a/\u00101\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020*2\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002¢\u0006\u0004\b1\u00100\u001a\u0015\u00103\u001a\u0004\u0018\u00010\u0019*\u000202H\u0002¢\u0006\u0004\b3\u00104\u001a\u001f\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u0002052\u0006\u0010\u0018\u001a\u00020\u0002H\u0007¢\u0006\u0004\b7\u00108\u001a\u001d\u0010=\u001a\u00020\u000f2\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>¨\u0006A²\u0006\u000e\u0010?\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldl2/r;", "section", "", "isLoyaltyActive", "hideHeader", "Ll2/h;", "contentStartPadding", "contentEndPadding", "isNativeCheckout", "isPriceDetailsOptimisationEnabled", "Lkotlin/Function1;", "Lsy/s7;", "Lkotlin/ParameterName;", "name", "content", "", "lodgingPolicyDialogContent", "Lkotlin/Function0;", "onLodgingPolicyDialogMoreInfoClick", "showReserveButton", "A", "(Ldl2/r;ZZFFZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Y", "(Ldl2/r;Landroidx/compose/runtime/a;I)Z", "shouldEnablePriceDetailsOptimisation", "Ldl2/h;", "onClick", "B", "(Ldl2/r;ZZFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "w", "(Ldl2/r;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lge/d5;", "badge", "N", "(Landroidx/compose/ui/Modifier;Lge/d5;Landroidx/compose/runtime/a;II)V", "", "header", "u", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "Ldl2/u;", "totalItems", "P", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "totalItem", "X", "(Ldl2/u;Lkotlin/jvm/functions/Function1;)V", "W", "Lrx/uc;", "U", "(Lrx/uc;)Ldl2/h;", "Ldl2/e;", "footer", "r", "(Ldl2/e;ZLandroidx/compose/runtime/a;I)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "V", "(Lxv3/o0;Landroidx/compose/material/f2;)V", "currentBottomSheet", "isVisibleBottomSheet", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dl2.h1 */
/* loaded from: classes2.dex */
public final class C22334h1 {

    /* compiled from: PriceDetailsSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl2.h1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f77213d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<InformationPopover> f77214e;

        /* compiled from: PriceDetailsSection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dl2.h1$a$a, reason: collision with other inner class name */
        public static final class C89634a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<InformationPopover> f77215d;

            public C89634a(InterfaceC53449i1<InformationPopover> interfaceC53449i1) {
                this.f77215d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m65330a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2011753549, i14, -1, "com.eg.shareduicomponents.pricedetails.PriceDetailsSection.<anonymous>.<anonymous> (PriceDetailsSection.kt:96)");
                }
                C22364q.m65419g(C22334h1.m65287J(this.f77215d), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m65330a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(C2738f2 c2738f2, InterfaceC53449i1<InformationPopover> interfaceC53449i1) {
            this.f77213d = c2738f2;
            this.f77214e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m65329a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1780720106, i14, -1, "com.eg.shareduicomponents.pricedetails.PriceDetailsSection.<anonymous> (PriceDetailsSection.kt:93)");
            }
            C87004d.m273023d(new AbstractC7990d.b(null, null, false, C76975c.m241308e(2011753549, true, new C89634a(this.f77214e), interfaceC3048a, 54), 3, null), C3519q2.m15206a(Modifier.INSTANCE, "PriceDetailsAdditionalInformationPopoverViewBottomSheet"), this.f77213d, true, null, interfaceC3048a, AbstractC7990d.b.f41029f | 3120 | (C2738f2.f14586e << 6), 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65329a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceDetailsSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.pricedetails.PriceDetailsSectionKt$collapseBottomSheet$1", m123675f = "PriceDetailsSection.kt", m123676l = {441, Defaults.TLS_PORT}, m123677m = "invokeSuspend")
    /* renamed from: dl2.h1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77216d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f77217e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f77217e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f77217e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f77216d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L3c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.material.f2 r5 = r4.f77217e
                boolean r5 = r5.m10812l()
                if (r5 == 0) goto L31
                androidx.compose.material.f2 r5 = r4.f77217e
                r4.f77216d = r3
                java.lang.Object r4 = r5.m10810j(r4)
                if (r4 != r0) goto L3c
                goto L3b
            L31:
                androidx.compose.material.f2 r5 = r4.f77217e
                r4.f77216d = r2
                java.lang.Object r4 = r5.m10814n(r4)
                if (r4 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: dl2.C22334h1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65278A(@org.jetbrains.annotations.NotNull final dl2.PriceDetailsData r25, boolean r26, boolean r27, float r28, float r29, boolean r30, boolean r31, kotlin.jvm.functions.Function3<? super sy.LodgingPolicyDialog, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.C22334h1.m65278A(dl2.r, boolean, boolean, float, float, boolean, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.ui.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65279B(@org.jetbrains.annotations.NotNull final dl2.PriceDetailsData r27, boolean r28, boolean r29, final float r30, final float r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, boolean r33, kotlin.jvm.functions.Function3<? super sy.LodgingPolicyDialog, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super dl2.InformationPopover, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.C22334h1.m65279B(dl2.r, boolean, boolean, float, float, kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m65280C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m65281D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m65282E(PriceDetailsData priceDetailsData, boolean z14, boolean z15, float f14, float f15, Function2 function2, boolean z16, Function3 function3, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65279B(priceDetailsData, z14, z15, f14, f15, function2, z16, function3, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m65283F() {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m65284G(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC53449i1 interfaceC53449i1, InformationPopover it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m65288K(interfaceC53449i1, it);
        m65299V(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m65285H(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        m65299V(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m65286I(PriceDetailsData priceDetailsData, boolean z14, boolean z15, float f14, float f15, boolean z16, boolean z17, Function3 function3, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65278A(priceDetailsData, z14, z15, f14, f15, z16, z17, function3, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final InformationPopover m65287J(InterfaceC53449i1<InformationPopover> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: K */
    public static final void m65288K(InterfaceC53449i1<InformationPopover> interfaceC53449i1, InformationPopover informationPopover) {
        interfaceC53449i1.setValue(informationPopover);
    }

    /* renamed from: L */
    public static final boolean m65289L(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: M */
    public static final void m65290M(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public static final void m65291N(Modifier modifier, final EgdsLoyaltyBadge egdsLoyaltyBadge, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1192478087);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsLoyaltyBadge) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1192478087, i16, -1, "com.eg.shareduicomponents.pricedetails.PricingLoyaltyBadge (PriceDetailsSection.kt:281)");
            }
            EgdsLoyaltyBadge egdsLoyaltyBadge2 = new EgdsLoyaltyBadge(egdsLoyaltyBadge != null ? egdsLoyaltyBadge.getAccessibility() : null, egdsLoyaltyBadge != null ? egdsLoyaltyBadge.getEgdsElementId() : null, egdsLoyaltyBadge != null ? egdsLoyaltyBadge.getText() : null, egdsLoyaltyBadge != null ? egdsLoyaltyBadge.getTheme() : null, egdsLoyaltyBadge != null ? egdsLoyaltyBadge.getSize() : null, egdsLoyaltyBadge != null ? egdsLoyaltyBadge.getGraphic() : null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C35322c.m105599c(C1998d1.m7352o(C3519q2.m15206a(C1998d1.m7352o(modifier3, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), "EGDSLoyaltyBadge"), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), egdsLoyaltyBadge2, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22334h1.m65292O(modifier2, egdsLoyaltyBadge, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m65292O(Modifier modifier, EgdsLoyaltyBadge egdsLoyaltyBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65291N(modifier, egdsLoyaltyBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015b  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65293P(final java.util.List<dl2.PriceDetailsLineItem> r19, kotlin.jvm.functions.Function1<? super dl2.InformationPopover, kotlin.Unit> r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.C22334h1.m65293P(java.util.List, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final Unit m65294Q(PriceDetailsLineItem priceDetailsLineItem, Function1 function1) {
        m65300W(priceDetailsLineItem, function1);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m65295R(PriceDetailsLineItem priceDetailsLineItem, Function1 function1) {
        m65301X(priceDetailsLineItem, function1);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m65296S(List list, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65293P(list, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final InformationPopover m65298U(PricePresentationAdditionalInformationDialog pricePresentationAdditionalInformationDialog) {
        Collection collectionM123527n;
        List<AdditionalInformationPopoverGridSection.SubSection> listM208836a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pricePresentationAdditionalInformationDialog.m209054b().iterator();
        while (it.hasNext()) {
            AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection = ((PricePresentationAdditionalInformationDialog.EnrichedSecondary) it.next()).getAdditionalInformationPopoverSection().getAdditionalInformationPopoverGridSection();
            if (additionalInformationPopoverGridSection == null || (listM208836a = additionalInformationPopoverGridSection.m208836a()) == null) {
                collectionM123527n = C41063f.m123527n();
            } else {
                List<AdditionalInformationPopoverGridSection.SubSection> list = listM208836a;
                collectionM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    collectionM123527n.add(C22370s.m65443f((AdditionalInformationPopoverGridSection.SubSection) it4.next()));
                }
            }
            arrayList.addAll(collectionM123527n);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new InformationPopover(C41063f.m123527n(), C41063f.m123527n(), arrayList);
    }

    /* renamed from: V */
    public static final void m65299V(@NotNull InterfaceC84103o0 coroutineScope, @NotNull C2738f2 bottomSheetDialogState) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogState, "bottomSheetDialogState");
        C84086k.m264625d(coroutineScope, null, null, new b(bottomSheetDialogState, null), 3, null);
    }

    /* renamed from: W */
    public static final void m65300W(PriceDetailsLineItem priceDetailsLineItem, Function1<? super InformationPopover, Unit> function1) {
        InformationPopover informationPopover;
        PricePresentationAdditionalInformationDialog additionalInformationDialog = priceDetailsLineItem.getAdditionalInformationDialog();
        if (additionalInformationDialog == null || (informationPopover = m65298U(additionalInformationDialog)) == null) {
            informationPopover = priceDetailsLineItem.getInformationPopover();
        }
        if (informationPopover == null || function1 == null) {
            return;
        }
        function1.invoke(informationPopover);
    }

    /* renamed from: X */
    public static final void m65301X(PriceDetailsLineItem priceDetailsLineItem, Function1<? super InformationPopover, Unit> function1) {
        InformationPopover additionalInformationPopover = priceDetailsLineItem.getAdditionalInformationPopover();
        if (additionalInformationPopover == null || !additionalInformationPopover.m65277d() || function1 == null) {
            return;
        }
        function1.invoke(additionalInformationPopover);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0102  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m65302Y(dl2.PriceDetailsData r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.C22334h1.m65302Y(dl2.r, androidx.compose.runtime.a, int):boolean");
    }

    /* renamed from: r */
    public static final void m65320r(@NotNull final Footer footer, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        List<FooterLineItem> listM65259a;
        final boolean z15 = z14;
        Intrinsics.checkNotNullParameter(footer, "footer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-539069620);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(footer) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-539069620, i16, -1, "com.eg.shareduicomponents.pricedetails.FooterSection (PriceDetailsSection.kt:395)");
            }
            String title = footer.getTitle();
            if ((title == null || title.length() == 0) && ((listM65259a = footer.m65259a()) == null || listM65259a.isEmpty())) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.v0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C22334h1.m65321s(footer, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "FooterSectionColumn");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC52076d enumC52076d = C81455a.m257918a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())) ? EnumC52076d.f208148e : EnumC52076d.f208149f;
            String title2 = footer.getTitle();
            interfaceC3048aMo12172C.mo12271u(-320045779);
            if (title2 != null) {
                C22362p0.m65404s(title2, enumC52076d, null, null, z15, interfaceC3048aMo12172C, (i16 << 9) & 57344, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<FooterLineItem> listM65259a2 = footer.m65259a();
            interfaceC3048aMo12172C.mo12271u(-320036803);
            if (listM65259a2 != null) {
                for (FooterLineItem footerLineItem : listM65259a2) {
                    String title3 = footerLineItem.getTitle();
                    if (title3 == null) {
                        title3 = "";
                    }
                    C22362p0.m65404s(title3, C68038n.m213519a(footerLineItem.getWeight()), footerLineItem.getIcon(), footerLineItem.getMark(), z14, interfaceC3048aMo12172C, (i16 << 9) & 57344, 0);
                }
            }
            z15 = z14;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-320024144);
            if (C81455a.m257923f((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: dl2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22334h1.m65322t(footer, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m65321s(Footer footer, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65320r(footer, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m65322t(Footer footer, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65320r(footer, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m65323u(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1795906088);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1795906088, i15, -1, "com.eg.shareduicomponents.pricedetails.HeaderSection (PriceDetailsSection.kt:300)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22334h1.m65324v(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m65324v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65323u(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0159  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65325w(@org.jetbrains.annotations.NotNull final dl2.PriceDetailsData r25, boolean r26, boolean r27, kotlin.jvm.functions.Function1<? super dl2.InformationPopover, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.C22334h1.m65325w(dl2.r, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m65326x(PriceDetailsLineItem priceDetailsLineItem, Function1 function1) {
        InformationPopover informationPopover;
        if (priceDetailsLineItem.getDisclaimerIcon() != null && (informationPopover = priceDetailsLineItem.getInformationPopover()) != null && function1 != null) {
            function1.invoke(informationPopover);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m65327y(PriceDetailsLineItem priceDetailsLineItem, Function1 function1) {
        InformationPopover additionalInformationPopover = priceDetailsLineItem.getAdditionalInformationPopover();
        if (additionalInformationPopover != null && function1 != null) {
            function1.invoke(additionalInformationPopover);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m65328z(PriceDetailsData priceDetailsData, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65325w(priceDetailsData, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
