package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.InterfaceC45853e0;
import p724x1.C81400d;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: ClickableText.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001av\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "Lx1/v0;", "style", "", "softWrap", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "maxLines", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;Landroidx/compose/ui/Modifier;Lx1/v0;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.e */
/* loaded from: classes.dex */
public final class C2376e {

    /* compiled from: ClickableText.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.e$b */
    public static final class b extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextLayoutResult> f12331d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12332e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1, Function1<? super TextLayoutResult, Unit> function1) {
            super(1);
            this.f12331d = interfaceC53449i1;
            this.f12332e = function1;
        }

        /* renamed from: a */
        public final void m8967a(@NotNull TextLayoutResult textLayoutResult) {
            this.f12331d.setValue(textLayoutResult);
            this.f12332e.invoke(textLayoutResult);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8967a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: ClickableText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.e$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f12333d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12334e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f12335f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12336g;

        /* renamed from: h */
        public final /* synthetic */ int f12337h;

        /* renamed from: i */
        public final /* synthetic */ int f12338i;

        /* renamed from: j */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12339j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Integer, Unit> f12340k;

        /* renamed from: l */
        public final /* synthetic */ int f12341l;

        /* renamed from: m */
        public final /* synthetic */ int f12342m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C81400d c81400d, Modifier modifier, TextStyle textStyle, boolean z14, int i14, int i15, Function1<? super TextLayoutResult, Unit> function1, Function1<? super Integer, Unit> function12, int i16, int i17) {
            super(2);
            this.f12333d = c81400d;
            this.f12334e = modifier;
            this.f12335f = textStyle;
            this.f12336g = z14;
            this.f12337h = i14;
            this.f12338i = i15;
            this.f12339j = function1;
            this.f12340k = function12;
            this.f12341l = i16;
            this.f12342m = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2376e.m8965a(this.f12333d, this.f12334e, this.f12335f, this.f12336g, this.f12337h, this.f12338i, this.f12339j, this.f12340k, interfaceC3048a, C53512x1.m167679a(this.f12341l | 1), this.f12342m);
        }
    }

    /* compiled from: ClickableText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1", m123675f = "ClickableText.kt", m123676l = {87}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.e$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12343d;

        /* renamed from: e */
        public /* synthetic */ Object f12344e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<TextLayoutResult> f12345f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f12346g;

        /* compiled from: ClickableText.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "pos", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.e$d$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<TextLayoutResult> f12347d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f12348e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
                super(1);
                this.f12347d = interfaceC53449i1;
                this.f12348e = function1;
            }

            /* renamed from: a */
            public final void m8968a(long j14) {
                TextLayoutResult value = this.f12347d.getValue();
                if (value != null) {
                    this.f12348e.invoke(Integer.valueOf(value.m257712x(j14)));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m8968a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53449i1<TextLayoutResult> interfaceC53449i1, Function1<? super Integer, Unit> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f12345f = interfaceC53449i1;
            this.f12346g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f12345f, this.f12346g, continuation);
            dVar.f12344e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12343d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f12344e;
                a aVar = new a(this.f12345f, this.f12346g);
                this.f12343d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, aVar, this, 7, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8965a(@org.jetbrains.annotations.NotNull p724x1.C81400d r24, androidx.compose.p019ui.Modifier r25, p724x1.TextStyle r26, boolean r27, int r28, int r29, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2376e.m8965a(x1.d, androidx.compose.ui.Modifier, x1.v0, boolean, int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* compiled from: ClickableText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.e$a */
    public static final class a extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final a f12330d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8966a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8966a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }
}
