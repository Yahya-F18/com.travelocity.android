package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import ef3.InterfaceC24699c;
import jp2.C37754d;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C73824t;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import od3.InterfaceC57374c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qp2.C62888b;
import tz2.InterfaceC74571c;
import xv3.InterfaceC84103o0;

/* compiled from: TypeAheadComponent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aQ\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001au\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016²\u0006\u000e\u0010\u0012\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lfp2/l2;", "", "eventHandler", "Lfp2/m2;", "typeaheadData", "", "supportPlayback", "showSearchInputTextItem", "useCustomInputTextFeatures", "u", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lfp2/m2;ZZZLandroidx/compose/runtime/a;II)V", "Ljp2/d;", "viewModel", "Landroid/content/Context;", "context", "showTypeAhead", "modifyShowTypeAhead", "l", "(Landroidx/compose/ui/Modifier;Ljp2/d;Lfp2/m2;Lkotlin/jvm/functions/Function1;Landroid/content/Context;ZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp2.k2 */
/* loaded from: classes2.dex */
public final class C27763k2 {

    /* compiled from: TypeAheadComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.TypeAheadComponentKt$TypeAhead$1$1", m123675f = "TypeAheadComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fp2.k2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102647d;

        /* renamed from: e */
        public final /* synthetic */ Context f102648e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74571c f102649f;

        /* renamed from: g */
        public final /* synthetic */ C37754d f102650g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, InterfaceC74571c interfaceC74571c, C37754d c37754d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f102648e = context;
            this.f102649f = interfaceC74571c;
            this.f102650g = c37754d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f102648e, this.f102649f, this.f102650g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f102647d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C62888b.f250853a.m195807e(this.f102648e, this.f102649f.getGooglePlacesApiKey());
            C37754d c37754d = this.f102650g;
            Resources resources = this.f102648e.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            c37754d.m113066t3(true, resources);
            this.f102650g.m113060H3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0 A[PHI: r17
  0x00f0: PHI (r17v20 int) = (r17v4 int), (r17v7 int), (r17v8 int) binds: [B:86:0x00ee, B:93:0x0100, B:92:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82701l(androidx.compose.p019ui.Modifier r36, final jp2.C37754d r37, final kotlin.TypeaheadData r38, final kotlin.jvm.functions.Function1<? super kotlin.AbstractC27767l2, kotlin.Unit> r39, final android.content.Context r40, boolean r41, final boolean r42, boolean r43, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27763k2.m82701l(androidx.compose.ui.Modifier, jp2.d, fp2.m2, kotlin.jvm.functions.Function1, android.content.Context, boolean, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m82702m(C37754d c37754d, TypeaheadData typeaheadData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String value = c37754d.getInputValue().getValue();
        if (value.length() == 0) {
            value = typeaheadData.getTextFieldPlaceHolder();
        }
        C77035t.m241632d0(semantics, value);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m82703n(Function1 function1, boolean z14, Function1 function12) {
        function1.invoke(AbstractC27767l2.c.f102664a);
        if (z14) {
            function12.invoke(Boolean.FALSE);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m82704o(Function1 function1, C37754d c37754d, Function1 function12) {
        function1.invoke(new AbstractC27767l2.d(c37754d.getInputValue().getValue().length() == 0));
        function12.invoke(Boolean.FALSE);
        c37754d.m113059G3();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m82705p(C37754d c37754d, Function1 function1, Context context, Function1 function12, InterfaceC24699c typeaheadItem) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        InterfaceC57374c interfaceC57374cM232875g = C73824t.m232875g(typeaheadItem);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c37754d.onItemClick(interfaceC57374cM232875g, function1, resources);
        function12.invoke(Boolean.FALSE);
        c37754d.m113059G3();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m82706q(C37754d c37754d, Context context, InterfaceC24699c typeaheadItem) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c37754d.m113057D3(typeaheadItem, resources);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m82707r(C37754d c37754d, Context context, String newInput) {
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        c37754d.onInputChanged(newInput);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c37754d.m113066t3(false, resources);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m82708s(C37754d c37754d, Function1 function1, Context context, Function1 function12, InterfaceC24699c typeaheadItem, int i14) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        InterfaceC57374c interfaceC57374cM232875g = C73824t.m232875g(typeaheadItem);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        c37754d.onItemClick(interfaceC57374cM232875g, function1, resources);
        function12.invoke(Boolean.FALSE);
        c37754d.m113059G3();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m82709t(Modifier modifier, C37754d c37754d, TypeaheadData typeaheadData, Function1 function1, Context context, boolean z14, boolean z15, boolean z16, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m82701l(modifier, c37754d, typeaheadData, function1, context, z14, z15, z16, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82710u(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.AbstractC27767l2, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.TypeaheadData r20, final boolean r21, boolean r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27763k2.m82710u(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, fp2.m2, boolean, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final InterfaceC53449i1 m82711v() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: w */
    public static final boolean m82712w(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m82713x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final Unit m82714y(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m82713x(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m82715z(Modifier modifier, Function1 function1, TypeaheadData typeaheadData, boolean z14, boolean z15, boolean z16, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m82710u(modifier, function1, typeaheadData, z14, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
