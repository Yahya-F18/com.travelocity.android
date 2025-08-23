package y82;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import ke.HttpURI;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ResidencyDetailsInput;
import md0.m53;
import p390ku.InsurtechStandardLinkWrapper;
import p390ku.InsurtechTextWrapperElement;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: InsurtechTextWrapperElement.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aK\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/xa;", "insurtechTextWrapperElement", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function2;", "Lmd0/l53;", "Lmd0/m53;", "onResidencyChange", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "d", "(Lku/xa;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.k2 */
/* loaded from: classes19.dex */
public final class C85031k2 {

    /* compiled from: InsurtechTextWrapperElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.k2$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f350102d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechTextWrapperElement$lambda$14$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f350102d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C85031k2.m267425j(this.f350102d, p04);
        }
    }

    /* compiled from: InsurtechTextWrapperElement.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.k2$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f350103d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechTextWrapperElement$lambda$14$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f350103d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C85031k2.m267420e(this.f350103d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267419d(@org.jetbrains.annotations.NotNull final p390ku.InsurtechTextWrapperElement r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super md0.ResidencyDetailsInput, ? super md0.m53, kotlin.Unit> r21, androidx.compose.p019ui.InterfaceC3070c.b r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85031k2.m267419d(ku.xa, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.ui.c$b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m267420e(InterfaceC53449i1<String> interfaceC53449i1) {
        m267423h(interfaceC53449i1, null);
    }

    /* renamed from: f */
    public static final String m267421f(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final Unit m267422g(Function2 function2, ResidencyDetailsInput residencyChange, m53 m53Var, List list) {
        Intrinsics.checkNotNullParameter(residencyChange, "residencyChange");
        function2.invoke(residencyChange, m53Var);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m267423h(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: i */
    public static final Unit m267424i(InsurtechStandardLinkWrapper insurtechStandardLinkWrapper, InterfaceC74590v interfaceC74590v, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        HttpURI httpURI = insurtechStandardLinkWrapper.getLink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        String value = httpURI != null ? httpURI.getValue() : null;
        if (value != null) {
            m267423h(interfaceC53449i1, value);
        }
        C68042r.m213549l(interfaceC74590v, insurtechStandardLinkWrapper.getLink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m267425j(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m267423h(interfaceC53449i1, str);
    }

    /* renamed from: k */
    public static final Unit m267426k(InsurtechTextWrapperElement insurtechTextWrapperElement, Function0 function0, Function2 function2, InterfaceC3070c.b bVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267419d(insurtechTextWrapperElement, function0, function2, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
