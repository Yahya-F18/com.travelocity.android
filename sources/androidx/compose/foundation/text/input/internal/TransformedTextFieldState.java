package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p031b0.InterfaceC5805a;
import p031b0.InterfaceC5807c;
import p164d0.EnumC21028c;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: TransformedTextFieldState.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 .2\u00020\u0001:\u0002EGB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016J \u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\"J4\u0010)\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00132\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010+\u001a\u00020'2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\"J\r\u0010/\u001a\u00020\f¢\u0006\u0004\b/\u0010\"J\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\"J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\"J\u0018\u00102\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u000fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b7\u00103J\u0018\u0010;\u001a\u00020:2\u0006\u00109\u001a\u000208H\u0086@¢\u0006\u0004\b;\u0010<J\u001a\u0010>\u001a\u00020'2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001e\u0010M\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010J\u0018\u00010I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010O\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010J\u0018\u00010I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR+\u0010W\u001a\u00020P2\u0006\u0010Q\u001a\u00020P8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0011\u0010[\u001a\u00020X8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0011\u0010]\u001a\u00020X8F¢\u0006\u0006\u001a\u0004\b\\\u0010ZR\u0011\u0010_\u001a\u00020X8F¢\u0006\u0006\u001a\u0004\b^\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006`"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "", "Landroidx/compose/foundation/text/input/TextFieldState;", "textFieldState", "Lb0/a;", "inputTransformation", "Landroidx/compose/foundation/text/input/internal/o;", "codepointTransformation", "Lb0/c;", "outputTransformation", "<init>", "(Landroidx/compose/foundation/text/input/TextFieldState;Lb0/a;Landroidx/compose/foundation/text/input/internal/o;Lb0/c;)V", "", "C", "(Lb0/a;)V", "", "transformedOffset", "q", "(I)V", "Lx1/t0;", "transformedRange", "y", "(J)V", "untransformedRange", "z", "Lb0/h;", "type", "m", "(IJ)V", "", "newText", "s", "(Ljava/lang/CharSequence;)V", "x", "()V", "h", "range", "Ld0/c;", "undoBehavior", "", "restartImeIfContentChanges", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/CharSequence;JLd0/c;Z)V", "clearComposition", "t", "(Ljava/lang/CharSequence;ZLd0/c;)V", PhoneLaunchActivity.TAG, "e", "B", "r", "p", "(J)J", "offset", "n", "(I)J", "o", "Landroidx/compose/foundation/text/input/TextFieldState$a;", "notifyImeListener", "", "g", "(Landroidx/compose/foundation/text/input/TextFieldState$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/TextFieldState;", "b", "Landroidx/compose/foundation/text/input/internal/o;", "Ln0/d3;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/d3;", "outputTransformedText", "d", "codepointTransformedText", "Landroidx/compose/foundation/text/input/internal/y2;", "<set-?>", "Ln0/i1;", "j", "()Landroidx/compose/foundation/text/input/internal/y2;", "A", "(Landroidx/compose/foundation/text/input/internal/y2;)V", "selectionWedgeAffinity", "Lb0/d;", "k", "()Lb0/d;", "untransformedText", "i", "outputText", "l", "visualText", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class TransformedTextFieldState {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextFieldState textFieldState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC2482o codepointTransformation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final InterfaceC53426d3<TransformedText> outputTransformedText = null;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final InterfaceC53426d3<TransformedText> codepointTransformedText;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectionWedgeAffinity;

    /* compiled from: TransformedTextFieldState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$a;", "", "<init>", "()V", "Lb0/d;", "untransformedValue", "Landroidx/compose/foundation/text/input/internal/o;", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/y2;", "wedgeAffinity", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$b;", "d", "(Lb0/d;Landroidx/compose/foundation/text/input/internal/o;Landroidx/compose/foundation/text/input/internal/y2;)Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$b;", "Lx1/t0;", "range", "Landroidx/compose/foundation/text/input/internal/t2;", "mapping", PhoneLaunchActivity.TAG, "(JLandroidx/compose/foundation/text/input/internal/t2;Landroidx/compose/foundation/text/input/internal/y2;)J", "e", "(JLandroidx/compose/foundation/text/input/internal/t2;)J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: TransformedTextFieldState.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$a$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f12477a;

            static {
                int[] iArr = new int[EnumC2486o3.values().length];
                try {
                    iArr[EnumC2486o3.Start.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2486o3.End.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f12477a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: g */
        public static /* synthetic */ long m9159g(Companion companion, long j14, C2541t2 c2541t2, SelectionWedgeAffinity selectionWedgeAffinity, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                selectionWedgeAffinity = null;
            }
            return companion.m9162f(j14, c2541t2, selectionWedgeAffinity);
        }

        @JvmStatic
        /* renamed from: d */
        public final TransformedText m9160d(C5808d untransformedValue, InterfaceC2482o codepointTransformation, SelectionWedgeAffinity wedgeAffinity) {
            C2541t2 c2541t2 = new C2541t2();
            CharSequence charSequenceM9576a = C2487p.m9576a(untransformedValue, codepointTransformation, c2541t2);
            C81433t0 c81433t0M257755b = null;
            if (charSequenceM9576a == untransformedValue) {
                return null;
            }
            long jM9162f = m9162f(untransformedValue.getSelection(), c2541t2, wedgeAffinity);
            C81433t0 composition = untransformedValue.getComposition();
            if (composition != null) {
                c81433t0M257755b = C81433t0.m257755b(TransformedTextFieldState.INSTANCE.m9162f(composition.getPackedValue(), c2541t2, wedgeAffinity));
            }
            return new TransformedText(new C5808d(charSequenceM9576a, jM9162f, c81433t0M257755b, null, 8, null), c2541t2);
        }

        @JvmStatic
        /* renamed from: e */
        public final long m9161e(long range, C2541t2 mapping) {
            long jM9742b = mapping.m9742b(C81433t0.m257767n(range));
            long jM9742b2 = C81433t0.m257761h(range) ? jM9742b : mapping.m9742b(C81433t0.m257762i(range));
            int iMin = Math.min(C81433t0.m257765l(jM9742b), C81433t0.m257765l(jM9742b2));
            int iMax = Math.max(C81433t0.m257764k(jM9742b), C81433t0.m257764k(jM9742b2));
            return C81433t0.m257766m(range) ? C81435u0.m257778b(iMax, iMin) : C81435u0.m257778b(iMin, iMax);
        }

        @JvmStatic
        /* renamed from: f */
        public final long m9162f(long range, C2541t2 mapping, SelectionWedgeAffinity wedgeAffinity) {
            long jM9743c = mapping.m9743c(C81433t0.m257767n(range));
            long jM9743c2 = C81433t0.m257761h(range) ? jM9743c : mapping.m9743c(C81433t0.m257762i(range));
            int iMin = Math.min(C81433t0.m257765l(jM9743c), C81433t0.m257765l(jM9743c2));
            int iMax = Math.max(C81433t0.m257764k(jM9743c), C81433t0.m257764k(jM9743c2));
            long jM257778b = C81433t0.m257766m(range) ? C81435u0.m257778b(iMax, iMin) : C81435u0.m257778b(iMin, iMax);
            if (C81433t0.m257761h(range) && !C81433t0.m257761h(jM257778b)) {
                EnumC2486o3 startAffinity = wedgeAffinity != null ? wedgeAffinity.getStartAffinity() : null;
                int i14 = startAffinity == null ? -1 : a.f12477a[startAffinity.ordinal()];
                if (i14 != -1) {
                    if (i14 == 1) {
                        return C81435u0.m257777a(C81433t0.m257767n(jM257778b));
                    }
                    if (i14 == 2) {
                        return C81435u0.m257777a(C81433t0.m257762i(jM257778b));
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            return jM257778b;
        }

        public Companion() {
        }
    }

    /* compiled from: TransformedTextFieldState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$b;", "", "Lb0/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/foundation/text/input/internal/t2;", "offsetMapping", "<init>", "(Lb0/d;Landroidx/compose/foundation/text/input/internal/t2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb0/d;", "b", "()Lb0/d;", "Landroidx/compose/foundation/text/input/internal/t2;", "()Landroidx/compose/foundation/text/input/internal/t2;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$b, reason: from toString */
    public static final /* data */ class TransformedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final C5808d text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final C2541t2 offsetMapping;

        public TransformedText(@NotNull C5808d c5808d, @NotNull C2541t2 c2541t2) {
            this.text = c5808d;
            this.offsetMapping = c2541t2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C2541t2 getOffsetMapping() {
            return this.offsetMapping;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C5808d getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransformedText)) {
                return false;
            }
            TransformedText transformedText = (TransformedText) other;
            return Intrinsics.m123810e(this.text, transformedText.text) && Intrinsics.m123810e(this.offsetMapping, transformedText.offsetMapping);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.offsetMapping.hashCode();
        }

        @NotNull
        public String toString() {
            return "TransformedText(text=" + ((Object) this.text) + ", offsetMapping=" + this.offsetMapping + ')';
        }
    }

    /* compiled from: TransformedTextFieldState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$b;", "g", "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$c */
    public static final class C2409c extends Lambda implements Function0<TransformedText> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2482o f12481e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2409c(InterfaceC2482o interfaceC2482o) {
            super(0);
            this.f12481e = interfaceC2482o;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TransformedText invoke() {
            C5808d c5808dM9050l;
            TransformedText transformedText;
            Companion companion = TransformedTextFieldState.INSTANCE;
            InterfaceC53426d3 interfaceC53426d3 = TransformedTextFieldState.this.outputTransformedText;
            if (interfaceC53426d3 == null || (transformedText = (TransformedText) interfaceC53426d3.getValue()) == null || (c5808dM9050l = transformedText.getText()) == null) {
                c5808dM9050l = TransformedTextFieldState.this.textFieldState.m9050l();
            }
            return companion.m9160d(c5808dM9050l, this.f12481e, TransformedTextFieldState.this.m9141j());
        }
    }

    /* compiled from: TransformedTextFieldState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState", m123675f = "TransformedTextFieldState.kt", m123676l = {679}, m123677m = "collectImeNotifications")
    /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$d */
    public static final class C2410d extends ContinuationImpl {

        /* renamed from: d */
        public Object f12482d;

        /* renamed from: e */
        public Object f12483e;

        /* renamed from: f */
        public /* synthetic */ Object f12484f;

        /* renamed from: h */
        public int f12486h;

        public C2410d(Continuation<? super C2410d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12484f = obj;
            this.f12486h |= Integer.MIN_VALUE;
            return TransformedTextFieldState.this.m9138g(null, this);
        }
    }

    /* compiled from: TransformedTextFieldState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.TransformedTextFieldState$e */
    public static final class C2411e extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: e */
        public final /* synthetic */ TextFieldState.InterfaceC2397a f12488e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2411e(TextFieldState.InterfaceC2397a interfaceC2397a) {
            super(1);
            this.f12488e = interfaceC2397a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            TransformedTextFieldState.this.textFieldState.m9053o(this.f12488e);
        }
    }

    public TransformedTextFieldState(@NotNull TextFieldState textFieldState, InterfaceC5805a interfaceC5805a, InterfaceC2482o interfaceC2482o, InterfaceC5807c interfaceC5807c) {
        this.textFieldState = textFieldState;
        this.codepointTransformation = interfaceC2482o;
        this.codepointTransformedText = interfaceC2482o != null ? C53493s2.m167617d(new C2409c(interfaceC2482o)) : null;
        this.selectionWedgeAffinity = C53513x2.m167685f(new SelectionWedgeAffinity(EnumC2486o3.Start), null, 2, null);
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC5805a m9128b(TransformedTextFieldState transformedTextFieldState) {
        transformedTextFieldState.getClass();
        return null;
    }

    /* renamed from: u */
    public static /* synthetic */ void m9131u(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, boolean z14, EnumC21028c enumC21028c, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            enumC21028c = EnumC21028c.MergeIfPossible;
        }
        transformedTextFieldState.m9151t(charSequence, z14, enumC21028c);
    }

    /* renamed from: w */
    public static /* synthetic */ void m9132w(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, long j14, EnumC21028c enumC21028c, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            enumC21028c = EnumC21028c.MergeIfPossible;
        }
        EnumC21028c enumC21028c2 = enumC21028c;
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        transformedTextFieldState.m9152v(charSequence, j14, enumC21028c2, z14);
    }

    /* renamed from: A */
    public final void m9133A(@NotNull SelectionWedgeAffinity selectionWedgeAffinity) {
        this.selectionWedgeAffinity.setValue(selectionWedgeAffinity);
    }

    /* renamed from: B */
    public final void m9134B() {
        this.textFieldState.getUndoState().m9063b();
    }

    /* renamed from: e */
    public final void m9136e() {
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m9461u(C81433t0.m257762i(mainBuffer.m9453m()), C81433t0.m257762i(mainBuffer.m9453m()));
        textFieldState.m9043e(null, true, enumC21028c);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransformedTextFieldState)) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) other;
        if (!Intrinsics.m123810e(this.textFieldState, transformedTextFieldState.textFieldState) || !Intrinsics.m123810e(this.codepointTransformation, transformedTextFieldState.codepointTransformation)) {
            return false;
        }
        transformedTextFieldState.getClass();
        return Intrinsics.m123810e(null, null);
    }

    /* renamed from: f */
    public final void m9137f() {
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m9461u(C81433t0.m257764k(mainBuffer.m9453m()), C81433t0.m257764k(mainBuffer.m9453m()));
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9138g(@org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.TextFieldState.InterfaceC2397a r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text.input.internal.TransformedTextFieldState.C2410d
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$d r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState.C2410d) r0
            int r1 = r0.f12486h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12486h = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$d r0 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12484f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f12486h
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r4 = r0.f12483e
            androidx.compose.foundation.text.input.TextFieldState$a r4 = (androidx.compose.foundation.text.input.TextFieldState.InterfaceC2397a) r4
            java.lang.Object r4 = r0.f12482d
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState) r4
            kotlin.ResultKt.m122984b(r6)
            goto L6d
        L39:
            kotlin.ResultKt.m122984b(r6)
            r0.f12482d = r4
            r0.f12483e = r5
            r0.f12486h = r3
            xv3.p r6 = new xv3.p
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)
            r6.<init>(r2, r3)
            r6.m264689B()
            androidx.compose.foundation.text.input.TextFieldState r2 = m9130d(r4)
            r2.m9041c(r5)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState$e r2 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState$e
            r2.<init>(r5)
            r6.mo106807O(r2)
            java.lang.Object r4 = r6.m264711u()
            java.lang.Object r5 = du3.C23268a.m68194g()
            if (r4 != r5) goto L6a
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        L6a:
            if (r4 != r1) goto L6d
            return r1
        L6d:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m9138g(androidx.compose.foundation.text.input.TextFieldState$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h */
    public final void m9139h() {
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.NeverMerge;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m9444d(C81433t0.m257765l(mainBuffer.m9453m()), C81433t0.m257764k(mainBuffer.m9453m()));
        mainBuffer.m9461u(C81433t0.m257765l(mainBuffer.m9453m()), C81433t0.m257765l(mainBuffer.m9453m()));
        textFieldState.m9043e(null, true, enumC21028c);
    }

    public int hashCode() {
        int iHashCode = this.textFieldState.hashCode() * 31;
        InterfaceC2482o interfaceC2482o = this.codepointTransformation;
        return (iHashCode + (interfaceC2482o != null ? interfaceC2482o.hashCode() : 0)) * 31;
    }

    @NotNull
    /* renamed from: i */
    public final C5808d m9140i() {
        TransformedText value;
        C5808d text;
        InterfaceC53426d3<TransformedText> interfaceC53426d3 = this.outputTransformedText;
        return (interfaceC53426d3 == null || (value = interfaceC53426d3.getValue()) == null || (text = value.getText()) == null) ? m9142k() : text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: j */
    public final SelectionWedgeAffinity m9141j() {
        return (SelectionWedgeAffinity) this.selectionWedgeAffinity.getValue();
    }

    @NotNull
    /* renamed from: k */
    public final C5808d m9142k() {
        return this.textFieldState.m9050l();
    }

    @NotNull
    /* renamed from: l */
    public final C5808d m9143l() {
        TransformedText value;
        C5808d text;
        InterfaceC53426d3<TransformedText> interfaceC53426d3 = this.codepointTransformedText;
        return (interfaceC53426d3 == null || (value = interfaceC53426d3.getValue()) == null || (text = value.getText()) == null) ? m9140i() : text;
    }

    /* renamed from: m */
    public final void m9144m(int type, long transformedRange) {
        long jM9146o = m9146o(transformedRange);
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        textFieldState.getMainBuffer().m9460t(type, C81433t0.m257767n(jM9146o), C81433t0.m257762i(jM9146o));
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* renamed from: n */
    public final long m9145n(int offset) {
        TransformedText value;
        TransformedText value2;
        InterfaceC53426d3<TransformedText> interfaceC53426d3 = this.outputTransformedText;
        C2541t2 offsetMapping = null;
        C2541t2 offsetMapping2 = (interfaceC53426d3 == null || (value2 = interfaceC53426d3.getValue()) == null) ? null : value2.getOffsetMapping();
        InterfaceC53426d3<TransformedText> interfaceC53426d32 = this.codepointTransformedText;
        if (interfaceC53426d32 != null && (value = interfaceC53426d32.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        long jM9742b = offsetMapping != null ? offsetMapping.m9742b(offset) : C81435u0.m257777a(offset);
        return offsetMapping2 != null ? INSTANCE.m9161e(jM9742b, offsetMapping2) : jM9742b;
    }

    /* renamed from: o */
    public final long m9146o(long range) {
        TransformedText value;
        TransformedText value2;
        InterfaceC53426d3<TransformedText> interfaceC53426d3 = this.outputTransformedText;
        C2541t2 offsetMapping = null;
        C2541t2 offsetMapping2 = (interfaceC53426d3 == null || (value2 = interfaceC53426d3.getValue()) == null) ? null : value2.getOffsetMapping();
        InterfaceC53426d3<TransformedText> interfaceC53426d32 = this.codepointTransformedText;
        if (interfaceC53426d32 != null && (value = interfaceC53426d32.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        if (offsetMapping != null) {
            range = INSTANCE.m9161e(range, offsetMapping);
        }
        return offsetMapping2 != null ? INSTANCE.m9161e(range, offsetMapping2) : range;
    }

    /* renamed from: p */
    public final long m9147p(long range) {
        TransformedText value;
        TransformedText value2;
        InterfaceC53426d3<TransformedText> interfaceC53426d3 = this.outputTransformedText;
        C2541t2 offsetMapping = null;
        C2541t2 offsetMapping2 = (interfaceC53426d3 == null || (value2 = interfaceC53426d3.getValue()) == null) ? null : value2.getOffsetMapping();
        InterfaceC53426d3<TransformedText> interfaceC53426d32 = this.codepointTransformedText;
        if (interfaceC53426d32 != null && (value = interfaceC53426d32.getValue()) != null) {
            offsetMapping = value.getOffsetMapping();
        }
        if (offsetMapping2 != null) {
            range = Companion.m9159g(INSTANCE, range, offsetMapping2, null, 4, null);
        }
        return offsetMapping != null ? INSTANCE.m9162f(range, offsetMapping, m9141j()) : range;
    }

    /* renamed from: q */
    public final void m9148q(int transformedOffset) {
        m9154y(C81435u0.m257777a(transformedOffset));
    }

    /* renamed from: r */
    public final void m9149r() {
        this.textFieldState.getUndoState().m9062a();
    }

    /* renamed from: s */
    public final void m9150s(@NotNull CharSequence newText) {
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        C2453i0.m9421b(mainBuffer);
        C2453i0.m9420a(mainBuffer, newText.toString(), 1);
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* renamed from: t */
    public final void m9151t(@NotNull CharSequence newText, boolean clearComposition, @NotNull EnumC21028c undoBehavior) {
        TextFieldState textFieldState = this.textFieldState;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        if (clearComposition) {
            mainBuffer.m9443c();
        }
        long jM9453m = mainBuffer.m9453m();
        mainBuffer.m9457q(C81433t0.m257765l(jM9453m), C81433t0.m257764k(jM9453m), newText);
        int iM257765l = C81433t0.m257765l(jM9453m) + newText.length();
        mainBuffer.m9461u(iM257765l, iM257765l);
        textFieldState.m9043e(null, true, undoBehavior);
    }

    @NotNull
    public String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.textFieldState + ", outputTransformation=" + ((Object) null) + ", outputTransformedText=" + this.outputTransformedText + ", codepointTransformation=" + this.codepointTransformation + ", codepointTransformedText=" + this.codepointTransformedText + ", outputText=\"" + ((Object) m9140i()) + "\", visualText=\"" + ((Object) m9143l()) + "\")";
    }

    /* renamed from: v */
    public final void m9152v(@NotNull CharSequence newText, long range, @NotNull EnumC21028c undoBehavior, boolean restartImeIfContentChanges) {
        TextFieldState textFieldState = this.textFieldState;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        long jM9146o = m9146o(range);
        mainBuffer.m9457q(C81433t0.m257765l(jM9146o), C81433t0.m257764k(jM9146o), newText);
        int iM257765l = C81433t0.m257765l(jM9146o) + newText.length();
        mainBuffer.m9461u(iM257765l, iM257765l);
        textFieldState.m9043e(null, restartImeIfContentChanges, undoBehavior);
    }

    /* renamed from: x */
    public final void m9153x() {
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        C2458j0 mainBuffer = textFieldState.getMainBuffer();
        mainBuffer.m9461u(0, mainBuffer.m9452l());
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* renamed from: y */
    public final void m9154y(long transformedRange) {
        m9155z(m9146o(transformedRange));
    }

    /* renamed from: z */
    public final void m9155z(long untransformedRange) {
        TextFieldState textFieldState = this.textFieldState;
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        textFieldState.getMainBuffer().m9461u(C81433t0.m257767n(untransformedRange), C81433t0.m257762i(untransformedRange));
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* renamed from: C */
    public final void m9135C(InterfaceC5805a inputTransformation) {
    }
}
