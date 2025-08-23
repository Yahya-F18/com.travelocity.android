package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.C2623p0;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21159k;
import p166d2.C21165n;
import p166d2.C21173r;
import p166d2.CommitTextCommand;
import p166d2.DeleteSurroundingTextCommand;
import p166d2.InterfaceC21154h0;
import p166d2.InterfaceC21155i;
import p166d2.TextFieldValue;
import p724x1.C81433t0;

/* compiled from: TextFieldKeyInput.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0000\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\u0016*\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001c\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J(\u0010,\u001a\u00020\u00162\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b*H\u0002¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010;\u001a\u0004\b>\u0010=R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b,\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010HR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010IR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010JR\u001a\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010K\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, m122960d2 = {"Landroidx/compose/foundation/text/o0;", "", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "Landroidx/compose/foundation/text/selection/q0;", "selectionManager", "Ld2/q0;", "value", "", "editable", "singleLine", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "preparedSelectionState", "Ld2/h0;", "offsetMapping", "Landroidx/compose/foundation/text/g1;", "undoManager", "Landroidx/compose/foundation/text/j;", "keyCombiner", "Landroidx/compose/foundation/text/q;", "keyMapping", "Lkotlin/Function1;", "", "onValueChange", "Ld2/r;", "imeAction", "<init>", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/q0;Ld2/q0;ZZLandroidx/compose/foundation/text/selection/TextPreparedSelectionState;Ld2/h0;Landroidx/compose/foundation/text/g1;Landroidx/compose/foundation/text/j;Landroidx/compose/foundation/text/q;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/input/key/c;", "event", "l", "(Landroid/view/KeyEvent;)Z", "", "Ld2/i;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)V", "e", "(Ld2/i;)V", "Ld2/a;", "m", "(Landroid/view/KeyEvent;)Ld2/a;", "Landroidx/compose/foundation/text/selection/p0;", "Lkotlin/ExtensionFunctionType;", "block", "g", "(Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/LegacyTextFieldState;", "j", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "b", "Landroidx/compose/foundation/text/selection/q0;", "h", "()Landroidx/compose/foundation/text/selection/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld2/q0;", "getValue", "()Ld2/q0;", "d", "Z", "getEditable", "()Z", "i", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "getPreparedSelectionState", "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "Ld2/h0;", "getOffsetMapping", "()Ld2/h0;", "Landroidx/compose/foundation/text/g1;", "k", "()Landroidx/compose/foundation/text/g1;", "Landroidx/compose/foundation/text/j;", "Landroidx/compose/foundation/text/q;", "Lkotlin/jvm/functions/Function1;", "I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.o0 */
/* loaded from: classes.dex */
public final class C2581o0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LegacyTextFieldState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2625q0 selectionManager;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextFieldValue value;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean editable;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean singleLine;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextPreparedSelectionState preparedSelectionState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21154h0 offsetMapping;

    /* renamed from: h, reason: from kotlin metadata */
    public final C2384g1 undoManager;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C2566j keyCombiner;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2584q keyMapping;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<TextFieldValue, Unit> onValueChange;

    /* renamed from: l, reason: from kotlin metadata */
    public final int imeAction;

    /* compiled from: TextFieldKeyInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "it", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.o0$a */
    public static final class a extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public static final a f13201d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
        }
    }

    /* compiled from: TextFieldKeyInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.o0$b */
    public static final class b extends Lambda implements Function1<C2623p0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2580o f13202d;

        /* renamed from: e */
        public final /* synthetic */ C2581o0 f13203e;

        /* renamed from: f */
        public final /* synthetic */ Ref.BooleanRef f13204f;

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$a */
        public static final class a extends Lambda implements Function1<C2623p0, Unit> {

            /* renamed from: d */
            public static final a f13205d = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final void m9888a(@NotNull C2623p0 c2623p0) {
                c2623p0.m9934A();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2623p0 c2623p0) {
                m9888a(c2623p0);
                return Unit.f159932a;
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$b, reason: collision with other inner class name */
        public static final class C89131b extends Lambda implements Function1<C2623p0, Unit> {

            /* renamed from: d */
            public static final C89131b f13206d = new C89131b();

            public C89131b() {
                super(1);
            }

            /* renamed from: a */
            public final void m9889a(@NotNull C2623p0 c2623p0) {
                c2623p0.m9942I();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2623p0 c2623p0) {
                m9889a(c2623p0);
                return Unit.f159932a;
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)Ld2/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$c */
        public static final class c extends Lambda implements Function1<C2623p0, InterfaceC21155i> {

            /* renamed from: d */
            public static final c f13207d = new c();

            public c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC21155i invoke(@NotNull C2623p0 c2623p0) {
                return new DeleteSurroundingTextCommand(C81433t0.m257762i(c2623p0.getSelection()) - c2623p0.m9971q(), 0);
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)Ld2/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$d */
        public static final class d extends Lambda implements Function1<C2623p0, InterfaceC21155i> {

            /* renamed from: d */
            public static final d f13208d = new d();

            public d() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC21155i invoke(@NotNull C2623p0 c2623p0) {
                int iM9967l = c2623p0.m9967l();
                if (iM9967l != -1) {
                    return new DeleteSurroundingTextCommand(0, iM9967l - C81433t0.m257762i(c2623p0.getSelection()));
                }
                return null;
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)Ld2/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$e */
        public static final class e extends Lambda implements Function1<C2623p0, InterfaceC21155i> {

            /* renamed from: d */
            public static final e f13209d = new e();

            public e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC21155i invoke(@NotNull C2623p0 c2623p0) {
                Integer numM9973t = c2623p0.m9973t();
                if (numM9973t == null) {
                    return null;
                }
                return new DeleteSurroundingTextCommand(C81433t0.m257762i(c2623p0.getSelection()) - numM9973t.intValue(), 0);
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)Ld2/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$f */
        public static final class f extends Lambda implements Function1<C2623p0, InterfaceC21155i> {

            /* renamed from: d */
            public static final f f13210d = new f();

            public f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC21155i invoke(@NotNull C2623p0 c2623p0) {
                Integer numM9968m = c2623p0.m9968m();
                if (numM9968m != null) {
                    return new DeleteSurroundingTextCommand(0, numM9968m.intValue() - C81433t0.m257762i(c2623p0.getSelection()));
                }
                return null;
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)Ld2/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$g */
        public static final class g extends Lambda implements Function1<C2623p0, InterfaceC21155i> {

            /* renamed from: d */
            public static final g f13211d = new g();

            public g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC21155i invoke(@NotNull C2623p0 c2623p0) {
                Integer numM9965i = c2623p0.m9965i();
                if (numM9965i == null) {
                    return null;
                }
                return new DeleteSurroundingTextCommand(C81433t0.m257762i(c2623p0.getSelection()) - numM9965i.intValue(), 0);
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Ld2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p0;)Ld2/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.o0$b$h */
        public static final class h extends Lambda implements Function1<C2623p0, InterfaceC21155i> {

            /* renamed from: d */
            public static final h f13212d = new h();

            public h() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC21155i invoke(@NotNull C2623p0 c2623p0) {
                Integer numM9963f = c2623p0.m9963f();
                if (numM9963f != null) {
                    return new DeleteSurroundingTextCommand(0, numM9963f.intValue() - C81433t0.m257762i(c2623p0.getSelection()));
                }
                return null;
            }
        }

        /* compiled from: TextFieldKeyInput.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.o0$b$i */
        public /* synthetic */ class i {

            /* renamed from: a */
            public static final /* synthetic */ int[] f13213a;

            static {
                int[] iArr = new int[EnumC2580o.values().length];
                try {
                    iArr[EnumC2580o.COPY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2580o.PASTE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2580o.CUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC2580o.LEFT_CHAR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC2580o.RIGHT_CHAR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC2580o.LEFT_WORD.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC2580o.RIGHT_WORD.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EnumC2580o.PREV_PARAGRAPH.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[EnumC2580o.NEXT_PARAGRAPH.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[EnumC2580o.UP.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[EnumC2580o.DOWN.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[EnumC2580o.PAGE_UP.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[EnumC2580o.PAGE_DOWN.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[EnumC2580o.LINE_START.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[EnumC2580o.LINE_END.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[EnumC2580o.LINE_LEFT.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[EnumC2580o.LINE_RIGHT.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[EnumC2580o.HOME.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[EnumC2580o.END.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[EnumC2580o.DELETE_PREV_CHAR.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[EnumC2580o.DELETE_NEXT_CHAR.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[EnumC2580o.DELETE_PREV_WORD.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[EnumC2580o.DELETE_NEXT_WORD.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[EnumC2580o.DELETE_FROM_LINE_START.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[EnumC2580o.DELETE_TO_LINE_END.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[EnumC2580o.NEW_LINE.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[EnumC2580o.TAB.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[EnumC2580o.SELECT_ALL.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[EnumC2580o.SELECT_LEFT_CHAR.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[EnumC2580o.SELECT_RIGHT_CHAR.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[EnumC2580o.SELECT_LEFT_WORD.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[EnumC2580o.SELECT_RIGHT_WORD.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                try {
                    iArr[EnumC2580o.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
                } catch (NoSuchFieldError unused33) {
                }
                try {
                    iArr[EnumC2580o.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
                } catch (NoSuchFieldError unused34) {
                }
                try {
                    iArr[EnumC2580o.SELECT_LINE_START.ordinal()] = 35;
                } catch (NoSuchFieldError unused35) {
                }
                try {
                    iArr[EnumC2580o.SELECT_LINE_END.ordinal()] = 36;
                } catch (NoSuchFieldError unused36) {
                }
                try {
                    iArr[EnumC2580o.SELECT_LINE_LEFT.ordinal()] = 37;
                } catch (NoSuchFieldError unused37) {
                }
                try {
                    iArr[EnumC2580o.SELECT_LINE_RIGHT.ordinal()] = 38;
                } catch (NoSuchFieldError unused38) {
                }
                try {
                    iArr[EnumC2580o.SELECT_UP.ordinal()] = 39;
                } catch (NoSuchFieldError unused39) {
                }
                try {
                    iArr[EnumC2580o.SELECT_DOWN.ordinal()] = 40;
                } catch (NoSuchFieldError unused40) {
                }
                try {
                    iArr[EnumC2580o.SELECT_PAGE_UP.ordinal()] = 41;
                } catch (NoSuchFieldError unused41) {
                }
                try {
                    iArr[EnumC2580o.SELECT_PAGE_DOWN.ordinal()] = 42;
                } catch (NoSuchFieldError unused42) {
                }
                try {
                    iArr[EnumC2580o.SELECT_HOME.ordinal()] = 43;
                } catch (NoSuchFieldError unused43) {
                }
                try {
                    iArr[EnumC2580o.SELECT_END.ordinal()] = 44;
                } catch (NoSuchFieldError unused44) {
                }
                try {
                    iArr[EnumC2580o.DESELECT.ordinal()] = 45;
                } catch (NoSuchFieldError unused45) {
                }
                try {
                    iArr[EnumC2580o.UNDO.ordinal()] = 46;
                } catch (NoSuchFieldError unused46) {
                }
                try {
                    iArr[EnumC2580o.REDO.ordinal()] = 47;
                } catch (NoSuchFieldError unused47) {
                }
                try {
                    iArr[EnumC2580o.CHARACTER_PALETTE.ordinal()] = 48;
                } catch (NoSuchFieldError unused48) {
                }
                f13213a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EnumC2580o enumC2580o, C2581o0 c2581o0, Ref.BooleanRef booleanRef) {
            super(1);
            this.f13202d = enumC2580o;
            this.f13203e = c2581o0;
            this.f13204f = booleanRef;
        }

        /* renamed from: a */
        public final void m9887a(@NotNull C2623p0 c2623p0) {
            TextFieldValue textFieldValueM9003g;
            TextFieldValue textFieldValueM9000c;
            switch (i.f13213a[this.f13202d.ordinal()]) {
                case 1:
                    this.f13203e.getSelectionManager().m10296o(false);
                    break;
                case 2:
                    this.f13203e.getSelectionManager().m10274T();
                    break;
                case 3:
                    this.f13203e.getSelectionManager().m10299s();
                    break;
                case 4:
                    c2623p0.m9959b(a.f13205d);
                    break;
                case 5:
                    c2623p0.m9960c(C89131b.f13206d);
                    break;
                case 6:
                    c2623p0.m9935B();
                    break;
                case 7:
                    c2623p0.m9943J();
                    break;
                case 8:
                    c2623p0.m9940G();
                    break;
                case 9:
                    c2623p0.m9937D();
                    break;
                case 10:
                    c2623p0.m9950Q();
                    break;
                case 11:
                    c2623p0.m9979z();
                    break;
                case 12:
                    c2623p0.m10226c0();
                    break;
                case 13:
                    c2623p0.m10225b0();
                    break;
                case 14:
                    c2623p0.m9949P();
                    break;
                case 15:
                    c2623p0.m9946M();
                    break;
                case 16:
                    c2623p0.m9947N();
                    break;
                case 17:
                    c2623p0.m9948O();
                    break;
                case 18:
                    c2623p0.m9945L();
                    break;
                case 19:
                    c2623p0.m9944K();
                    break;
                case 20:
                    List<InterfaceC21155i> listM10222Y = c2623p0.m10222Y(c.f13207d);
                    if (listM10222Y != null) {
                        this.f13203e.m9879f(listM10222Y);
                        break;
                    }
                    break;
                case 21:
                    List<InterfaceC21155i> listM10222Y2 = c2623p0.m10222Y(d.f13208d);
                    if (listM10222Y2 != null) {
                        this.f13203e.m9879f(listM10222Y2);
                        break;
                    }
                    break;
                case 22:
                    List<InterfaceC21155i> listM10222Y3 = c2623p0.m10222Y(e.f13209d);
                    if (listM10222Y3 != null) {
                        this.f13203e.m9879f(listM10222Y3);
                        break;
                    }
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    List<InterfaceC21155i> listM10222Y4 = c2623p0.m10222Y(f.f13210d);
                    if (listM10222Y4 != null) {
                        this.f13203e.m9879f(listM10222Y4);
                        break;
                    }
                    break;
                case 24:
                    List<InterfaceC21155i> listM10222Y5 = c2623p0.m10222Y(g.f13211d);
                    if (listM10222Y5 != null) {
                        this.f13203e.m9879f(listM10222Y5);
                        break;
                    }
                    break;
                case 25:
                    List<InterfaceC21155i> listM10222Y6 = c2623p0.m10222Y(h.f13212d);
                    if (listM10222Y6 != null) {
                        this.f13203e.m9879f(listM10222Y6);
                        break;
                    }
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    if (!this.f13203e.getSingleLine()) {
                        this.f13203e.m9878e(new CommitTextCommand("\n", 1));
                        break;
                    } else {
                        this.f13203e.getState().m8827l().invoke(C21173r.m62145j(this.f13203e.imeAction));
                        break;
                    }
                case 27:
                    if (!this.f13203e.getSingleLine()) {
                        this.f13203e.m9878e(new CommitTextCommand("\t", 1));
                        break;
                    } else {
                        this.f13204f.f160321d = false;
                        break;
                    }
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    c2623p0.m9951R();
                    break;
                case 29:
                    c2623p0.m9934A().m9952S();
                    break;
                case 30:
                    c2623p0.m9942I().m9952S();
                    break;
                case 31:
                    c2623p0.m9935B().m9952S();
                    break;
                case 32:
                    c2623p0.m9943J().m9952S();
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    c2623p0.m9940G().m9952S();
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    c2623p0.m9937D().m9952S();
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    c2623p0.m9949P().m9952S();
                    break;
                case 36:
                    c2623p0.m9946M().m9952S();
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    c2623p0.m9947N().m9952S();
                    break;
                case 38:
                    c2623p0.m9948O().m9952S();
                    break;
                case 39:
                    c2623p0.m9950Q().m9952S();
                    break;
                case 40:
                    c2623p0.m9979z().m9952S();
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    c2623p0.m10226c0().m9952S();
                    break;
                case 42:
                    c2623p0.m10225b0().m9952S();
                    break;
                case 43:
                    c2623p0.m9945L().m9952S();
                    break;
                case 44:
                    c2623p0.m9944K().m9952S();
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    c2623p0.m9961d();
                    break;
                case 46:
                    C2384g1 undoManager = this.f13203e.getUndoManager();
                    if (undoManager != null) {
                        undoManager.m8999b(c2623p0.m10223Z());
                    }
                    C2384g1 undoManager2 = this.f13203e.getUndoManager();
                    if (undoManager2 != null && (textFieldValueM9003g = undoManager2.m9003g()) != null) {
                        this.f13203e.onValueChange.invoke(textFieldValueM9003g);
                        break;
                    }
                    break;
                case 47:
                    C2384g1 undoManager3 = this.f13203e.getUndoManager();
                    if (undoManager3 != null && (textFieldValueM9000c = undoManager3.m9000c()) != null) {
                        this.f13203e.onValueChange.invoke(textFieldValueM9000c);
                        break;
                    }
                    break;
                case 48:
                    C2582p.m9897b();
                    break;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2623p0 c2623p0) {
            m9887a(c2623p0);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C2581o0(LegacyTextFieldState legacyTextFieldState, C2625q0 c2625q0, TextFieldValue textFieldValue, boolean z14, boolean z15, TextPreparedSelectionState textPreparedSelectionState, InterfaceC21154h0 interfaceC21154h0, C2384g1 c2384g1, C2566j c2566j, InterfaceC2584q interfaceC2584q, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(legacyTextFieldState, c2625q0, textFieldValue, z14, z15, textPreparedSelectionState, interfaceC21154h0, c2384g1, c2566j, interfaceC2584q, function1, i14);
    }

    /* renamed from: e */
    public final void m9878e(InterfaceC21155i interfaceC21155i) {
        m9879f(C41062e.m123518e(interfaceC21155i));
    }

    /* renamed from: f */
    public final void m9879f(List<? extends InterfaceC21155i> list) {
        C21159k processor = this.state.getProcessor();
        List<? extends InterfaceC21155i> listT1 = CollectionsKt.m123358t1(list);
        listT1.add(0, new C21165n());
        this.onValueChange.invoke(processor.m62082b(listT1));
    }

    /* renamed from: g */
    public final void m9880g(Function1<? super C2623p0, Unit> block) {
        C2623p0 c2623p0 = new C2623p0(this.value, this.offsetMapping, this.state.m8825j(), this.preparedSelectionState);
        block.invoke(c2623p0);
        if (C81433t0.m257760g(c2623p0.getSelection(), this.value.getSelection()) && Intrinsics.m123810e(c2623p0.getAnnotatedString(), this.value.getText())) {
            return;
        }
        this.onValueChange.invoke(c2623p0.m10223Z());
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final C2625q0 getSelectionManager() {
        return this.selectionManager;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final LegacyTextFieldState getState() {
        return this.state;
    }

    /* renamed from: k, reason: from getter */
    public final C2384g1 getUndoManager() {
        return this.undoManager;
    }

    /* renamed from: l */
    public final boolean m9885l(@NotNull KeyEvent event) {
        EnumC2580o enumC2580oMo9901a;
        CommitTextCommand commitTextCommandM9886m = m9886m(event);
        if (commitTextCommandM9886m != null) {
            if (!this.editable) {
                return false;
            }
            m9878e(commitTextCommandM9886m);
            this.preparedSelectionState.m9919b();
            return true;
        }
        if (!C3254d.m13819e(C3255e.m13824b(event), C3254d.INSTANCE.m13820a()) || (enumC2580oMo9901a = this.keyMapping.mo9901a(event)) == null || (enumC2580oMo9901a.getEditsText() && !this.editable)) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f160321d = true;
        m9880g(new b(enumC2580oMo9901a, this, booleanRef));
        C2384g1 c2384g1 = this.undoManager;
        if (c2384g1 != null) {
            c2384g1.m8998a();
        }
        return booleanRef.f160321d;
    }

    /* renamed from: m */
    public final CommitTextCommand m9886m(KeyEvent event) {
        Integer numM9792a;
        if (C2585q0.m9902a(event) && (numM9792a = this.keyCombiner.m9792a(event)) != null) {
            return new CommitTextCommand(C2374d0.m8961a(new StringBuilder(), numM9792a.intValue()).toString(), 1);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2581o0(LegacyTextFieldState legacyTextFieldState, C2625q0 c2625q0, TextFieldValue textFieldValue, boolean z14, boolean z15, TextPreparedSelectionState textPreparedSelectionState, InterfaceC21154h0 interfaceC21154h0, C2384g1 c2384g1, C2566j c2566j, InterfaceC2584q interfaceC2584q, Function1<? super TextFieldValue, Unit> function1, int i14) {
        this.state = legacyTextFieldState;
        this.selectionManager = c2625q0;
        this.value = textFieldValue;
        this.editable = z14;
        this.singleLine = z15;
        this.preparedSelectionState = textPreparedSelectionState;
        this.offsetMapping = interfaceC21154h0;
        this.undoManager = c2384g1;
        this.keyCombiner = c2566j;
        this.keyMapping = interfaceC2584q;
        this.onValueChange = function1;
        this.imeAction = i14;
    }

    public /* synthetic */ C2581o0(LegacyTextFieldState legacyTextFieldState, C2625q0 c2625q0, TextFieldValue textFieldValue, boolean z14, boolean z15, TextPreparedSelectionState textPreparedSelectionState, InterfaceC21154h0 interfaceC21154h0, C2384g1 c2384g1, C2566j c2566j, InterfaceC2584q interfaceC2584q, Function1 function1, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(legacyTextFieldState, c2625q0, (i15 & 4) != 0 ? new TextFieldValue((String) null, 0L, (C81433t0) null, 7, (DefaultConstructorMarker) null) : textFieldValue, (i15 & 8) != 0 ? true : z14, (i15 & 16) != 0 ? false : z15, textPreparedSelectionState, (i15 & 64) != 0 ? InterfaceC21154h0.INSTANCE.m62075a() : interfaceC21154h0, (i15 & 128) != 0 ? null : c2384g1, c2566j, (i15 & 512) != 0 ? C2588s.m9909a() : interfaceC2584q, (i15 & 1024) != 0 ? a.f13201d : function1, i14, null);
    }
}
