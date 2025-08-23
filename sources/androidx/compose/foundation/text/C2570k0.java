package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.C2609i0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21064j;
import p165d1.C21068n;
import p166d2.C21159k;
import p166d2.C21173r;
import p166d2.C21176s0;
import p166d2.C21188y0;
import p166d2.ImeOptions;
import p166d2.InterfaceC21154h0;
import p166d2.InterfaceC21155i;
import p166d2.TextFieldValue;
import p166d2.TransformedText;
import p307i2.C33520k;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p724x1.C81400d;
import p724x1.C81431s0;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.SpanStyle;
import p724x1.TextLayoutResult;

/* compiled from: TextFieldDelegate.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/k0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.k0 */
/* loaded from: classes.dex */
public final class C2570k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TextFieldDelegate.kt */
    @Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJR\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 JG\u0010'\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b'\u0010(J/\u0010+\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020*H\u0001¢\u0006\u0004\b+\u0010,JC\u00105\u001a\u00020\u001e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u00101\u001a\u0002002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e022\b\u00104\u001a\u0004\u0018\u00010#H\u0001¢\u0006\u0004\b5\u00106JF\u00109\u001a\u00020\u001e2\u0006\u00108\u001a\u0002072\u0006\u0010\u0019\u001a\u00020*2\u0006\u00101\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e02H\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:JW\u0010A\u001a\u00020#2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00101\u001a\u0002002\u0006\u0010>\u001a\u00020=2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e022\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u001e02H\u0001¢\u0006\u0004\bA\u0010BJW\u0010C\u001a\u00020#2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00101\u001a\u0002002\u0006\u0010>\u001a\u00020=2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e022\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u001e02H\u0001¢\u0006\u0004\bC\u0010BJ3\u0010D\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u00101\u001a\u0002002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e02H\u0001¢\u0006\u0004\bD\u0010EJ \u0010I\u001a\u00020G2\u0006\u0010F\u001a\u00020\u00142\u0006\u0010H\u001a\u00020Gø\u0001\u0000¢\u0006\u0004\bI\u0010JJ:\u0010M\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010K\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010L\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006O"}, m122960d2 = {"Landroidx/compose/foundation/text/k0$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/g0;", "textDelegate", "Ll2/b;", "constraints", "Ll2/t;", "layoutDirection", "Lx1/o0;", "prevResultText", "Lkotlin/Triple;", "", "d", "(Landroidx/compose/foundation/text/g0;JLl2/t;Lx1/o0;)Lkotlin/Triple;", "Landroidx/compose/ui/graphics/d0;", "canvas", "Ld2/q0;", "value", "Lx1/t0;", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "Ld2/h0;", "offsetMapping", "textLayoutResult", "Landroidx/compose/ui/graphics/j1;", "highlightPaint", "Landroidx/compose/ui/graphics/Color;", "selectionBackgroundColor", "", "b", "(Landroidx/compose/ui/graphics/d0;Ld2/q0;JJLd2/h0;Lx1/o0;Landroidx/compose/ui/graphics/j1;J)V", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Ld2/y0;", "textInputSession", "", "hasFocus", "e", "(Ld2/q0;Landroidx/compose/foundation/text/g0;Lx1/o0;Landroidx/compose/ui/layout/w;Ld2/y0;ZLd2/h0;)V", "textFieldValue", "Landroidx/compose/foundation/text/x0;", "k", "(Ld2/y0;Ld2/q0;Ld2/h0;Landroidx/compose/foundation/text/x0;)V", "", "Ld2/i;", "ops", "Ld2/k;", "editProcessor", "Lkotlin/Function1;", "onValueChange", "session", "g", "(Ljava/util/List;Ld2/k;Lkotlin/jvm/functions/Function1;Ld2/y0;)V", "Ld1/g;", "position", "j", "(JLandroidx/compose/foundation/text/x0;Ld2/k;Ld2/h0;Lkotlin/jvm/functions/Function1;)V", "Ld2/s0;", "textInputService", "Ld2/s;", "imeOptions", "Ld2/r;", "onImeActionPerformed", "i", "(Ld2/s0;Ld2/q0;Ld2/k;Ld2/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ld2/y0;", "h", PhoneLaunchActivity.TAG, "(Ld2/y0;Ld2/k;Lkotlin/jvm/functions/Function1;)V", "compositionRange", "Ld2/z0;", "transformed", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLd2/z0;)Ld2/z0;", "range", "paint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/d0;JLd2/h0;Lx1/o0;Landroidx/compose/ui/graphics/j1;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.k0$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: TextFieldDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Ld2/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.k0$a$a, reason: collision with other inner class name */
        public static final class C89130a extends Lambda implements Function1<List<? extends InterfaceC21155i>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C21159k f13094d;

            /* renamed from: e */
            public final /* synthetic */ Function1<TextFieldValue, Unit> f13095e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<C21188y0> f13096f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89130a(C21159k c21159k, Function1<? super TextFieldValue, Unit> function1, Ref.ObjectRef<C21188y0> objectRef) {
                super(1);
                this.f13094d = c21159k;
                this.f13095e = function1;
                this.f13096f = objectRef;
            }

            /* renamed from: a */
            public final void m9811a(@NotNull List<? extends InterfaceC21155i> list) {
                C2570k0.INSTANCE.m9806g(list, this.f13094d, this.f13095e, this.f13096f.f160328d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC21155i> list) {
                m9811a(list);
                return Unit.f159932a;
            }
        }

        /* compiled from: TextFieldDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "matrix", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.k0$a$b */
        public static final class b extends Lambda implements Function1<C3171f1, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3348w f13097d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC3348w interfaceC3348w) {
                super(1);
                this.f13097d = interfaceC3348w;
            }

            /* renamed from: a */
            public final void m9812a(@NotNull float[] fArr) {
                if (this.f13097d.isAttached()) {
                    C3350x.m14159d(this.f13097d).mo14047B0(this.f13097d, fArr);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3171f1 c3171f1) {
                m9812a(c3171f1.getValues());
                return Unit.f159932a;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TransformedText m9800a(long compositionRange, @NotNull TransformedText transformed) {
            int iMo9798b = transformed.getOffsetMapping().mo9798b(C81433t0.m257767n(compositionRange));
            int iMo9798b2 = transformed.getOffsetMapping().mo9798b(C81433t0.m257762i(compositionRange));
            int iMin = Math.min(iMo9798b, iMo9798b2);
            int iMax = Math.max(iMo9798b, iMo9798b2);
            C81400d.a aVar = new C81400d.a(transformed.getText());
            aVar.m257444c(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61439, null), iMin, iMax);
            return new TransformedText(aVar.m257458q(), transformed.getOffsetMapping());
        }

        @JvmStatic
        /* renamed from: b */
        public final void m9801b(@NotNull InterfaceC3162d0 canvas, @NotNull TextFieldValue value, long selectionPreviewHighlightRange, long deletionPreviewHighlightRange, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull InterfaceC3187j1 highlightPaint, long selectionBackgroundColor) throws Throwable {
            if (!C81433t0.m257761h(selectionPreviewHighlightRange)) {
                highlightPaint.mo13406s(selectionBackgroundColor);
                m9802c(canvas, selectionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!C81433t0.m257761h(deletionPreviewHighlightRange)) {
                Color colorM13116j = Color.m13116j(textLayoutResult.getLayoutInput().getStyle().m257816h());
                if (colorM13116j.getValue() == 16) {
                    colorM13116j = null;
                }
                long value2 = colorM13116j != null ? colorM13116j.getValue() : Color.INSTANCE.m13131a();
                highlightPaint.mo13406s(Color.m13120n(value2, Color.m13123q(value2) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                m9802c(canvas, deletionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!C81433t0.m257761h(value.getSelection())) {
                highlightPaint.mo13406s(selectionBackgroundColor);
                m9802c(canvas, value.getSelection(), offsetMapping, textLayoutResult, highlightPaint);
            }
            C81431s0.f336546a.m257751a(canvas, textLayoutResult);
        }

        /* renamed from: c */
        public final void m9802c(InterfaceC3162d0 canvas, long range, InterfaceC21154h0 offsetMapping, TextLayoutResult textLayoutResult, InterfaceC3187j1 paint) {
            int iMo9798b = offsetMapping.mo9798b(C81433t0.m257765l(range));
            int iMo9798b2 = offsetMapping.mo9798b(C81433t0.m257764k(range));
            if (iMo9798b != iMo9798b2) {
                canvas.mo13213x(textLayoutResult.m257714z(iMo9798b, iMo9798b2), paint);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: d */
        public final Triple<Integer, Integer, TextLayoutResult> m9803d(@NotNull C2383g0 textDelegate, long constraints, @NotNull EnumC42771t layoutDirection, TextLayoutResult prevResultText) {
            TextLayoutResult textLayoutResultM8994l = textDelegate.m8994l(constraints, layoutDirection, prevResultText);
            return new Triple<>(Integer.valueOf(C42769r.m134846g(textLayoutResultM8994l.getSize())), Integer.valueOf(C42769r.m134845f(textLayoutResultM8994l.getSize())), textLayoutResultM8994l);
        }

        @JvmStatic
        /* renamed from: e */
        public final void m9804e(@NotNull TextFieldValue value, @NotNull C2383g0 textDelegate, @NotNull TextLayoutResult textLayoutResult, @NotNull InterfaceC3348w layoutCoordinates, @NotNull C21188y0 textInputSession, boolean hasFocus, @NotNull InterfaceC21154h0 offsetMapping) {
            if (hasFocus) {
                int iMo9798b = offsetMapping.mo9798b(C81433t0.m257764k(value.getSelection()));
                C21063i c21063iM257693d = iMo9798b < textLayoutResult.getLayoutInput().getText().length() ? textLayoutResult.m257693d(iMo9798b) : iMo9798b != 0 ? textLayoutResult.m257693d(iMo9798b - 1) : new C21063i(0.0f, 0.0f, 1.0f, C42769r.m134845f(C2573l0.m9826b(textDelegate.getStyle(), textDelegate.getDensity(), textDelegate.getFontFamilyResolver(), null, 0, 24, null)));
                long jMo14056l0 = layoutCoordinates.mo14056l0(C21062h.m61909a(c21063iM257693d.m61930o(), c21063iM257693d.m61933r()));
                textInputSession.m62271c(C21064j.m61944b(C21062h.m61909a(C21061g.m61896m(jMo14056l0), C21061g.m61897n(jMo14056l0)), C21068n.m61976a(c21063iM257693d.m61937v(), c21063iM257693d.m61929n())));
            }
        }

        @JvmStatic
        /* renamed from: f */
        public final void m9805f(@NotNull C21188y0 textInputSession, @NotNull C21159k editProcessor, @NotNull Function1<? super TextFieldValue, Unit> onValueChange) {
            onValueChange.invoke(TextFieldValue.m62127d(editProcessor.getMBufferState(), null, 0L, null, 3, null));
            textInputSession.m62269a();
        }

        @JvmStatic
        /* renamed from: g */
        public final void m9806g(@NotNull List<? extends InterfaceC21155i> ops, @NotNull C21159k editProcessor, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, C21188y0 session) {
            TextFieldValue textFieldValueM62082b = editProcessor.m62082b(ops);
            if (session != null) {
                session.m62272d(null, textFieldValueM62082b);
            }
            onValueChange.invoke(textFieldValueM62082b);
        }

        @JvmStatic
        @NotNull
        /* renamed from: h */
        public final C21188y0 m9807h(@NotNull C21176s0 textInputService, @NotNull TextFieldValue value, @NotNull C21159k editProcessor, @NotNull ImeOptions imeOptions, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, @NotNull Function1<? super C21173r, Unit> onImeActionPerformed) {
            return m9808i(textInputService, value, editProcessor, imeOptions, onValueChange, onImeActionPerformed);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, d2.y0] */
        @JvmStatic
        @NotNull
        /* renamed from: i */
        public final C21188y0 m9808i(@NotNull C21176s0 textInputService, @NotNull TextFieldValue value, @NotNull C21159k editProcessor, @NotNull ImeOptions imeOptions, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, @NotNull Function1<? super C21173r, Unit> onImeActionPerformed) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? M62176d = textInputService.m62176d(value, imeOptions, new C89130a(editProcessor, onValueChange, objectRef), onImeActionPerformed);
            objectRef.f160328d = M62176d;
            return M62176d;
        }

        @JvmStatic
        /* renamed from: j */
        public final void m9809j(long position, @NotNull C2649x0 textLayoutResult, @NotNull C21159k editProcessor, @NotNull InterfaceC21154h0 offsetMapping, @NotNull Function1<? super TextFieldValue, Unit> onValueChange) {
            onValueChange.invoke(TextFieldValue.m62127d(editProcessor.getMBufferState(), null, C81435u0.m257777a(offsetMapping.mo9797a(C2649x0.m10447e(textLayoutResult, position, false, 2, null))), null, 5, null));
        }

        @JvmStatic
        /* renamed from: k */
        public final void m9810k(@NotNull C21188y0 textInputSession, @NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull C2649x0 textLayoutResult) {
            InterfaceC3348w decorationBoxCoordinates;
            InterfaceC3348w innerTextFieldCoordinates = textLayoutResult.getInnerTextFieldCoordinates();
            if (innerTextFieldCoordinates == null || !innerTextFieldCoordinates.isAttached() || (decorationBoxCoordinates = textLayoutResult.getDecorationBoxCoordinates()) == null) {
                return;
            }
            textInputSession.m62273e(textFieldValue, offsetMapping, textLayoutResult.getValue(), new b(innerTextFieldCoordinates), C2609i0.m10135i(innerTextFieldCoordinates), innerTextFieldCoordinates.mo14054i0(decorationBoxCoordinates, false));
        }

        public Companion() {
        }
    }
}
