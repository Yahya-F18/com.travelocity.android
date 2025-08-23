package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.C2400a;
import androidx.compose.foundation.text.input.C2403d;
import androidx.compose.foundation.text.input.internal.C2458j0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p031b0.InterfaceC5805a;
import p164d0.EnumC21028c;
import p500p0.C59138b;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p760y0.AbstractC84454k;

/* compiled from: TextFieldState.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u000239B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0001¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b,\u0010+J4\u00101\u001a\u00020\u00112\u0006\u0010-\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102R\u001a\u00107\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u0010@\u001a\u0002088\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b?\u0010'\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010G\u001a\u00020\r2\u0006\u0010A\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR+\u0010L\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00148@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010B\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR \u0010R\u001a\u00020M8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010N\u0012\u0004\bQ\u0010'\u001a\u0004\bO\u0010PR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020(0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010TR\u0011\u0010Y\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0017\u0010\\\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bZ\u0010[\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006]"}, m122960d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "", "", "initialText", "Lx1/t0;", "initialSelection", "Landroidx/compose/foundation/text/input/d;", "initialTextUndoManager", "<init>", "(Ljava/lang/String;JLandroidx/compose/foundation/text/input/d;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lb0/a;", "inputTransformation", "", "restartImeIfContentChanges", "Ld0/c;", "undoBehavior", "", "e", "(Lb0/a;ZLd0/c;)V", "Lb0/d;", "oldValue", "newValue", "t", "(Lb0/d;Lb0/d;Z)V", "previousValue", "postValue", "Landroidx/compose/foundation/text/input/a$a;", "changes", "n", "(Lb0/d;Lb0/d;Landroidx/compose/foundation/text/input/a$a;Ld0/c;)V", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text/input/a;", "r", "()Landroidx/compose/foundation/text/input/a;", "d", "(Landroidx/compose/foundation/text/input/a;)V", PhoneLaunchActivity.TAG, "()V", "Landroidx/compose/foundation/text/input/TextFieldState$a;", "notifyImeListener", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/input/TextFieldState$a;)V", "o", "textFieldBuffer", "newComposition", "textChanged", "selectionChanged", "s", "(Landroidx/compose/foundation/text/input/a;Lx1/t0;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/d;", "j", "()Landroidx/compose/foundation/text/input/d;", "textUndoManager", "Landroidx/compose/foundation/text/input/internal/j0;", "b", "Landroidx/compose/foundation/text/input/internal/j0;", "g", "()Landroidx/compose/foundation/text/input/internal/j0;", "setMainBuffer$foundation_release", "(Landroidx/compose/foundation/text/input/internal/j0;)V", "getMainBuffer$foundation_release$annotations", "mainBuffer", "<set-?>", "Ln0/i1;", "m", "()Z", "p", "(Z)V", "isEditing", "l", "()Lb0/d;", "q", "(Lb0/d;)V", "value", "Landroidx/compose/foundation/text/input/UndoState;", "Landroidx/compose/foundation/text/input/UndoState;", "k", "()Landroidx/compose/foundation/text/input/UndoState;", "getUndoState$annotations", "undoState", "Lp0/b;", "Lp0/b;", "notifyImeListeners", "", "i", "()Ljava/lang/CharSequence;", TextNodeElement.JSON_PROPERTY_TEXT, "h", "()J", "selection", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class TextFieldState {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2403d textUndoManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C2458j0 mainBuffer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isEditing;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UndoState undoState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C59138b<InterfaceC2397a> notifyImeListeners;

    /* compiled from: TextFieldState.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/input/TextFieldState$a;", "", "Lb0/d;", "oldValue", "newValue", "", "restartImeIfContentChanges", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb0/d;Lb0/d;Z)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.TextFieldState$a */
    public interface InterfaceC2397a {
        /* renamed from: a */
        void mo9059a(@NotNull C5808d oldValue, @NotNull C5808d newValue, boolean restartImeIfContentChanges);
    }

    /* compiled from: TextFieldState.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/foundation/text/input/TextFieldState$b;", "Lx0/k;", "Landroidx/compose/foundation/text/input/TextFieldState;", "", "<init>", "()V", "Lx0/m;", "value", "b", "(Lx0/m;Landroidx/compose/foundation/text/input/TextFieldState;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/TextFieldState;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.TextFieldState$b */
    public static final class C2398b implements InterfaceC81233k<TextFieldState, Object> {

        /* renamed from: a */
        @NotNull
        public static final C2398b f12436a = new C2398b();

        @Override // p723x0.InterfaceC81233k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextFieldState restore(@NotNull Object value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) value;
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            Object obj3 = list.get(2);
            Object obj4 = list.get(3);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.Int");
            long jM257778b = C81435u0.m257778b(iIntValue, ((Integer) obj3).intValue());
            C2403d.Companion.C89114a c89114a = C2403d.Companion.C89114a.f12450a;
            Intrinsics.m123812g(obj4);
            C2403d c2403dM9095a = c89114a.restore(obj4);
            Intrinsics.m123812g(c2403dM9095a);
            return new TextFieldState(str, jM257778b, c2403dM9095a, null);
        }

        @Override // p723x0.InterfaceC81233k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull TextFieldState textFieldState) {
            return C41063f.m123530q(textFieldState.m9047i().toString(), Integer.valueOf(C81433t0.m257767n(textFieldState.m9046h())), Integer.valueOf(C81433t0.m257762i(textFieldState.m9046h())), C2403d.Companion.C89114a.f12450a.save(interfaceC81235m, textFieldState.getTextUndoManager()));
        }
    }

    /* compiled from: TextFieldState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.TextFieldState$c */
    public /* synthetic */ class C2399c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12437a;

        static {
            int[] iArr = new int[EnumC21028c.values().length];
            try {
                iArr[EnumC21028c.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21028c.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21028c.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12437a = iArr;
        }
    }

    public /* synthetic */ TextFieldState(String str, long j14, C2403d c2403d, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j14, c2403d);
    }

    /* renamed from: c */
    public final void m9041c(@NotNull InterfaceC2397a notifyImeListener) {
        this.notifyImeListeners.m185067c(notifyImeListener);
    }

    @PublishedApi
    /* renamed from: d */
    public final void m9042d(@NotNull C2400a newValue) {
        boolean z14 = newValue.m9067c().mo9078c() > 0;
        boolean zM257760g = true ^ C81433t0.m257760g(newValue.getSelectionInChars(), this.mainBuffer.m9453m());
        if (z14) {
            this.textUndoManager.m9086c();
        }
        m9057s(newValue, null, z14, zM257760g);
    }

    /* renamed from: e */
    public final void m9043e(InterfaceC5805a inputTransformation, boolean restartImeIfContentChanges, EnumC21028c undoBehavior) {
        C5808d c5808dM9050l = m9050l();
        if (this.mainBuffer.getChangeTracker().mo9078c() == 0 && C81433t0.m257760g(c5808dM9050l.getSelection(), this.mainBuffer.m9453m())) {
            if (Intrinsics.m123810e(c5808dM9050l.getComposition(), this.mainBuffer.m9447g()) && Intrinsics.m123810e(c5808dM9050l.m26272d(), this.mainBuffer.m9451k())) {
                return;
            }
            m9058t(m9050l(), new C5808d(this.mainBuffer.toString(), this.mainBuffer.m9453m(), this.mainBuffer.m9447g(), this.mainBuffer.m9451k(), null), restartImeIfContentChanges);
            return;
        }
        C5808d c5808d = new C5808d(this.mainBuffer.toString(), this.mainBuffer.m9453m(), this.mainBuffer.m9447g(), this.mainBuffer.m9451k(), null);
        if (inputTransformation == null) {
            m9058t(c5808dM9050l, c5808d, restartImeIfContentChanges);
            m9052n(c5808dM9050l, c5808d, this.mainBuffer.getChangeTracker(), undoBehavior);
            return;
        }
        C2400a c2400a = new C2400a(c5808d, this.mainBuffer.getChangeTracker(), c5808dM9050l, null, 8, null);
        inputTransformation.m26267a(c2400a);
        boolean zM130416u = C41405k.m130416u(c2400a.m9065a(), c5808d);
        boolean z14 = !zM130416u;
        boolean zM257760g = C81433t0.m257760g(c2400a.getSelectionInChars(), c5808d.getSelection());
        boolean z15 = !zM257760g;
        if (zM130416u && zM257760g) {
            m9058t(c5808dM9050l, C2400a.m9064l(c2400a, 0L, c5808d.getComposition(), 1, null), restartImeIfContentChanges);
        } else {
            m9057s(c2400a, null, z14, z15);
        }
        m9052n(c5808dM9050l, m9050l(), c2400a.m9067c(), undoBehavior);
    }

    @PublishedApi
    /* renamed from: f */
    public final void m9044f() {
        m9054p(false);
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final C2458j0 getMainBuffer() {
        return this.mainBuffer;
    }

    /* renamed from: h */
    public final long m9046h() {
        return m9050l().getSelection();
    }

    @NotNull
    /* renamed from: i */
    public final CharSequence m9047i() {
        return m9050l().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final C2403d getTextUndoManager() {
        return this.textUndoManager;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final UndoState getUndoState() {
        return this.undoState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: l */
    public final C5808d m9050l() {
        return (C5808d) this.value.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final boolean m9051m() {
        return ((Boolean) this.isEditing.getValue()).booleanValue();
    }

    /* renamed from: n */
    public final void m9052n(C5808d previousValue, C5808d postValue, C2400a.a changes, EnumC21028c undoBehavior) {
        int i14 = C2399c.f12437a[undoBehavior.ordinal()];
        if (i14 == 1) {
            this.textUndoManager.m9086c();
        } else if (i14 == 2) {
            C2404e.m9101c(this.textUndoManager, previousValue, postValue, changes, true);
        } else {
            if (i14 != 3) {
                return;
            }
            C2404e.m9101c(this.textUndoManager, previousValue, postValue, changes, false);
        }
    }

    /* renamed from: o */
    public final void m9053o(@NotNull InterfaceC2397a notifyImeListener) {
        this.notifyImeListeners.m185085w(notifyImeListener);
    }

    /* renamed from: p */
    public final void m9054p(boolean z14) {
        this.isEditing.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public final void m9055q(C5808d c5808d) {
        this.value.setValue(c5808d);
    }

    @PublishedApi
    @NotNull
    /* renamed from: r */
    public final C2400a m9056r() {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            if (m9051m()) {
                throw new IllegalStateException("TextFieldState does not support concurrent or nested editing.");
            }
            m9054p(true);
            return new C2400a(m9050l(), null, null, null, 14, null);
        } finally {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        }
    }

    /* renamed from: s */
    public final void m9057s(@NotNull C2400a textFieldBuffer, C81433t0 newComposition, boolean textChanged, boolean selectionChanged) {
        String string = this.mainBuffer.toString();
        C5808d c5808d = new C5808d(string, this.mainBuffer.m9453m(), this.mainBuffer.m9447g(), null, 8, null);
        boolean zM123810e = Intrinsics.m123810e(newComposition, this.mainBuffer.m9447g());
        if (textChanged) {
            this.mainBuffer = new C2458j0(textFieldBuffer.toString(), textFieldBuffer.getSelectionInChars(), (DefaultConstructorMarker) null);
        } else if (selectionChanged) {
            this.mainBuffer.m9461u(C81433t0.m257767n(textFieldBuffer.getSelectionInChars()), C81433t0.m257762i(textFieldBuffer.getSelectionInChars()));
        }
        if (newComposition == null || C81433t0.m257761h(newComposition.getPackedValue())) {
            this.mainBuffer.m9443c();
        } else {
            this.mainBuffer.m9458r(C81433t0.m257765l(newComposition.getPackedValue()), C81433t0.m257764k(newComposition.getPackedValue()));
        }
        if (textChanged || (!selectionChanged && !zM123810e)) {
            this.mainBuffer.m9443c();
        }
        if (textChanged) {
            string = textFieldBuffer.toString();
        }
        m9058t(c5808d, new C5808d(string, this.mainBuffer.m9453m(), this.mainBuffer.m9447g(), null, 8, null), true);
    }

    /* renamed from: t */
    public final void m9058t(C5808d oldValue, C5808d newValue, boolean restartImeIfContentChanges) {
        m9055q(newValue);
        m9044f();
        C59138b<InterfaceC2397a> c59138b = this.notifyImeListeners;
        int size = c59138b.getSize();
        if (size > 0) {
            InterfaceC2397a[] interfaceC2397aArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                interfaceC2397aArrM185078p[i14].mo9059a(oldValue, newValue, restartImeIfContentChanges);
                i14++;
            } while (i14 < size);
        }
    }

    @NotNull
    public String toString() {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            return "TextFieldState(selection=" + ((Object) C81433t0.m257770q(m9046h())) + ", text=\"" + ((Object) m9047i()) + "\")";
        } finally {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        }
    }

    public /* synthetic */ TextFieldState(String str, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j14);
    }

    public TextFieldState(String str, long j14, C2403d c2403d) {
        this.textUndoManager = c2403d;
        this.mainBuffer = new C2458j0(str, C81435u0.m257779c(j14, 0, str.length()), (DefaultConstructorMarker) null);
        this.isEditing = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.value = C53513x2.m167685f(new C5808d(str, j14, null, null, 12, null), null, 2, null);
        this.undoState = new UndoState(this);
        this.notifyImeListeners = new C59138b<>(new InterfaceC2397a[16], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextFieldState(String str, long j14) {
        this(str, j14, new C2403d(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), null);
    }
}
