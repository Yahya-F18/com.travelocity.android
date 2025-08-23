package androidx.compose.foundation.text.input.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC7402n;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p307i2.C33520k;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81427q0;
import p724x1.C81433t0;
import p724x1.SpanStyle;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;
import p760y0.AbstractC84451i0;
import p760y0.AbstractC84454k;
import p760y0.C84461p;
import p760y0.InterfaceC84447g0;

/* compiled from: TextFieldLayoutStateCache.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0003HIJB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b.\u0010/R/\u0010$\u001a\u0004\u0018\u00010#2\b\u00100\u001a\u0004\u0018\u00010#8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R/\u0010&\u001a\u0004\u0018\u00010%2\b\u00100\u001a\u0004\u0018\u00010%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j3;", "Ln0/d3;", "Lx1/o0;", "Ly0/g0;", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "singleLine", "softWrap", "", "E", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Lx1/v0;ZZ)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lc2/n$b;", "fontFamilyResolver", "Ll2/b;", "constraints", "A", "(Ll2/d;Ll2/t;Lc2/n$b;J)Lx1/o0;", "Ly0/i0;", "value", "prependStateRecord", "(Ly0/i0;)V", "previous", "current", "applied", "mergeRecords", "(Ly0/i0;Ly0/i0;Ly0/i0;)Ly0/i0;", "Landroidx/compose/foundation/text/input/internal/j3$c;", "nonMeasureInputs", "Landroidx/compose/foundation/text/input/internal/j3$b;", "measureInputs", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/foundation/text/input/internal/j3$c;Landroidx/compose/foundation/text/input/internal/j3$b;)Lx1/o0;", "Lx1/q0;", "B", "(Landroidx/compose/foundation/text/input/internal/j3$b;)Lx1/q0;", "Lb0/d;", "visualText", "l", "(Lb0/d;Landroidx/compose/foundation/text/input/internal/j3$c;Landroidx/compose/foundation/text/input/internal/j3$b;)Lx1/o0;", "<set-?>", "d", "Ln0/i1;", "s", "()Landroidx/compose/foundation/text/input/internal/j3$c;", "D", "(Landroidx/compose/foundation/text/input/internal/j3$c;)V", "e", "m", "()Landroidx/compose/foundation/text/input/internal/j3$b;", "C", "(Landroidx/compose/foundation/text/input/internal/j3$b;)V", PhoneLaunchActivity.TAG, "Lx1/q0;", "textMeasurer", "Landroidx/compose/foundation/text/input/internal/j3$a;", "g", "Landroidx/compose/foundation/text/input/internal/j3$a;", "record", "y", "()Lx1/o0;", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.j3 */
/* loaded from: classes.dex */
public final class C2461j3 implements InterfaceC53426d3<TextLayoutResult>, InterfaceC84447g0 {

    /* renamed from: f, reason: from kotlin metadata */
    public C81427q0 textMeasurer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 nonMeasureInputs = C53493s2.m167623j(null, NonMeasureInputs.INSTANCE.m9518a());

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 measureInputs = C53493s2.m167623j(null, MeasureInputs.INSTANCE.m9511a());

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public CacheRecord record = new CacheRecord();

    /* compiled from: TextFieldLayoutStateCache.kt */
    @Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00101\u001a\u0004\b7\u00103\"\u0004\b8\u00105R$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010H\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010N\u001a\u00020I8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u0010J\u001a\u0004\b;\u0010K\"\u0004\bL\u0010MR$\u0010U\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j3$a;", "Ly0/i0;", "<init>", "()V", "d", "()Ly0/i0;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "", "toString", "()Ljava/lang/String;", "", "Ljava/lang/CharSequence;", "s", "()Ljava/lang/CharSequence;", "D", "(Ljava/lang/CharSequence;)V", "visualText", "Lx1/t0;", "Lx1/t0;", "i", "()Lx1/t0;", "t", "(Lx1/t0;)V", "composition", "Lx1/v0;", "e", "Lx1/v0;", "r", "()Lx1/v0;", "C", "(Lx1/v0;)V", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", PhoneLaunchActivity.TAG, "Z", "p", "()Z", "A", "(Z)V", "singleLine", "g", "q", "B", "softWrap", "", "h", "F", "k", "()F", Defaults.ABLY_VERSION_PARAM, "(F)V", "densityValue", "m", "x", "fontScale", "Ll2/t;", "j", "Ll2/t;", "n", "()Ll2/t;", "y", "(Ll2/t;)V", "layoutDirection", "Lc2/n$b;", "Lc2/n$b;", "l", "()Lc2/n$b;", "w", "(Lc2/n$b;)V", "fontFamilyResolver", "Ll2/b;", "J", "()J", "u", "(J)V", "constraints", "Lx1/o0;", "Lx1/o0;", "o", "()Lx1/o0;", "z", "(Lx1/o0;)V", "layoutResult", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.j3$a, reason: from toString */
    public static final class CacheRecord extends AbstractC84451i0 {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public CharSequence visualText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public C81433t0 composition;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public TextStyle textStyle;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public boolean singleLine;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public boolean softWrap;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public EnumC42771t layoutDirection;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public AbstractC7402n.b fontFamilyResolver;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public TextLayoutResult layoutResult;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public float densityValue = Float.NaN;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public float fontScale = Float.NaN;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public long constraints = C42754c.m134740b(0, 0, 0, 0, 15, null);

        /* renamed from: A */
        public final void m9478A(boolean z14) {
            this.singleLine = z14;
        }

        /* renamed from: B */
        public final void m9479B(boolean z14) {
            this.softWrap = z14;
        }

        /* renamed from: C */
        public final void m9480C(TextStyle textStyle) {
            this.textStyle = textStyle;
        }

        /* renamed from: D */
        public final void m9481D(CharSequence charSequence) {
            this.visualText = charSequence;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
            CacheRecord cacheRecord = (CacheRecord) value;
            this.visualText = cacheRecord.visualText;
            this.composition = cacheRecord.composition;
            this.textStyle = cacheRecord.textStyle;
            this.singleLine = cacheRecord.singleLine;
            this.softWrap = cacheRecord.softWrap;
            this.densityValue = cacheRecord.densityValue;
            this.fontScale = cacheRecord.fontScale;
            this.layoutDirection = cacheRecord.layoutDirection;
            this.fontFamilyResolver = cacheRecord.fontFamilyResolver;
            this.constraints = cacheRecord.constraints;
            this.layoutResult = cacheRecord.layoutResult;
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new CacheRecord();
        }

        /* renamed from: i, reason: from getter */
        public final C81433t0 getComposition() {
            return this.composition;
        }

        /* renamed from: j, reason: from getter */
        public final long getConstraints() {
            return this.constraints;
        }

        /* renamed from: k, reason: from getter */
        public final float getDensityValue() {
            return this.densityValue;
        }

        /* renamed from: l, reason: from getter */
        public final AbstractC7402n.b getFontFamilyResolver() {
            return this.fontFamilyResolver;
        }

        /* renamed from: m, reason: from getter */
        public final float getFontScale() {
            return this.fontScale;
        }

        /* renamed from: n, reason: from getter */
        public final EnumC42771t getLayoutDirection() {
            return this.layoutDirection;
        }

        /* renamed from: o, reason: from getter */
        public final TextLayoutResult getLayoutResult() {
            return this.layoutResult;
        }

        /* renamed from: p, reason: from getter */
        public final boolean getSingleLine() {
            return this.singleLine;
        }

        /* renamed from: q, reason: from getter */
        public final boolean getSoftWrap() {
            return this.softWrap;
        }

        /* renamed from: r, reason: from getter */
        public final TextStyle getTextStyle() {
            return this.textStyle;
        }

        /* renamed from: s, reason: from getter */
        public final CharSequence getVisualText() {
            return this.visualText;
        }

        /* renamed from: t */
        public final void m9495t(C81433t0 c81433t0) {
            this.composition = c81433t0;
        }

        @NotNull
        public String toString() {
            return "CacheRecord(visualText=" + ((Object) this.visualText) + ", composition=" + this.composition + ", textStyle=" + this.textStyle + ", singleLine=" + this.singleLine + ", softWrap=" + this.softWrap + ", densityValue=" + this.densityValue + ", fontScale=" + this.fontScale + ", layoutDirection=" + this.layoutDirection + ", fontFamilyResolver=" + this.fontFamilyResolver + ", constraints=" + ((Object) C42753b.m134732q(this.constraints)) + ", layoutResult=" + this.layoutResult + ')';
        }

        /* renamed from: u */
        public final void m9496u(long j14) {
            this.constraints = j14;
        }

        /* renamed from: v */
        public final void m9497v(float f14) {
            this.densityValue = f14;
        }

        /* renamed from: w */
        public final void m9498w(AbstractC7402n.b bVar) {
            this.fontFamilyResolver = bVar;
        }

        /* renamed from: x */
        public final void m9499x(float f14) {
            this.fontScale = f14;
        }

        /* renamed from: y */
        public final void m9500y(EnumC42771t enumC42771t) {
            this.layoutDirection = enumC42771t;
        }

        /* renamed from: z */
        public final void m9501z(TextLayoutResult textLayoutResult) {
            this.layoutResult = textLayoutResult;
        }
    }

    /* compiled from: TextFieldLayoutStateCache.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0013\u0010\u001cR\u0017\u0010 \u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j3$b;", "", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lc2/n$b;", "fontFamilyResolver", "Ll2/b;", "constraints", "<init>", "(Ll2/d;Ll2/t;Lc2/n$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll2/d;", "b", "Ll2/t;", "g", "()Ll2/t;", "Lc2/n$b;", "e", "()Lc2/n$b;", "d", "J", "()J", "", "F", "()F", "densityValue", PhoneLaunchActivity.TAG, "fontScale", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.j3$b, reason: from toString */
    public static final class MeasureInputs {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: h */
        @NotNull
        public static final InterfaceC53489r2<MeasureInputs> f12772h = new a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC42755d density;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC42771t layoutDirection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC7402n.b fontFamilyResolver;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final long constraints;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float densityValue;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float fontScale;

        /* compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/j3$b$a", "Ln0/r2;", "Landroidx/compose/foundation/text/input/internal/j3$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j3$b;Landroidx/compose/foundation/text/input/internal/j3$b;)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.j3$b$a */
        public static final class a implements InterfaceC53489r2<MeasureInputs> {
            @Override // kotlin.InterfaceC53489r2
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean mo9509a(MeasureInputs a14, MeasureInputs b14) {
                if (a14 == null || b14 == null) {
                    return !((a14 == null) ^ (b14 == null));
                }
                return a14.getDensityValue() == b14.getDensityValue() && a14.getFontScale() == b14.getFontScale() && a14.getLayoutDirection() == b14.getLayoutDirection() && Intrinsics.m123810e(a14.getFontFamilyResolver(), b14.getFontFamilyResolver()) && C42753b.m134721f(a14.getConstraints(), b14.getConstraints());
            }
        }

        /* compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j3$b$b;", "", "<init>", "()V", "Ln0/r2;", "Landroidx/compose/foundation/text/input/internal/j3$b;", "mutationPolicy", "Ln0/r2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln0/r2;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.j3$b$b, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC53489r2<MeasureInputs> m9511a() {
                return MeasureInputs.f12772h;
            }

            public Companion() {
            }
        }

        public /* synthetic */ MeasureInputs(InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, AbstractC7402n.b bVar, long j14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC42755d, enumC42771t, bVar, j14);
        }

        /* renamed from: b, reason: from getter */
        public final long getConstraints() {
            return this.constraints;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final InterfaceC42755d getDensity() {
            return this.density;
        }

        /* renamed from: d, reason: from getter */
        public final float getDensityValue() {
            return this.densityValue;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final AbstractC7402n.b getFontFamilyResolver() {
            return this.fontFamilyResolver;
        }

        /* renamed from: f, reason: from getter */
        public final float getFontScale() {
            return this.fontScale;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final EnumC42771t getLayoutDirection() {
            return this.layoutDirection;
        }

        @NotNull
        public String toString() {
            return "MeasureInputs(density=" + this.density + ", densityValue=" + this.densityValue + ", fontScale=" + this.fontScale + ", layoutDirection=" + this.layoutDirection + ", fontFamilyResolver=" + this.fontFamilyResolver + ", constraints=" + ((Object) C42753b.m134732q(this.constraints)) + ')';
        }

        public MeasureInputs(InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, AbstractC7402n.b bVar, long j14) {
            this.density = interfaceC42755d;
            this.layoutDirection = enumC42771t;
            this.fontFamilyResolver = bVar;
            this.constraints = j14;
            this.densityValue = interfaceC42755d.getDensity();
            this.fontScale = interfaceC42755d.getFontScale();
        }
    }

    /* compiled from: TextFieldLayoutStateCache.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j3$c;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "singleLine", "softWrap", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Lx1/v0;ZZ)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "d", "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "b", "Lx1/v0;", "e", "()Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.j3$c, reason: from toString */
    public static final class NonMeasureInputs {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: f */
        @NotNull
        public static final InterfaceC53489r2<NonMeasureInputs> f12780f = new a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TransformedTextFieldState textFieldState;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextStyle textStyle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean singleLine;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean softWrap;

        /* compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/j3$c$a", "Ln0/r2;", "Landroidx/compose/foundation/text/input/internal/j3$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j3$c;Landroidx/compose/foundation/text/input/internal/j3$c;)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.j3$c$a */
        public static final class a implements InterfaceC53489r2<NonMeasureInputs> {
            @Override // kotlin.InterfaceC53489r2
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean mo9509a(NonMeasureInputs a14, NonMeasureInputs b14) {
                if (a14 == null || b14 == null) {
                    return !((a14 == null) ^ (b14 == null));
                }
                return a14.getTextFieldState() == b14.getTextFieldState() && Intrinsics.m123810e(a14.getTextStyle(), b14.getTextStyle()) && a14.getSingleLine() == b14.getSingleLine() && a14.getSoftWrap() == b14.getSoftWrap();
            }
        }

        /* compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j3$c$b;", "", "<init>", "()V", "Ln0/r2;", "Landroidx/compose/foundation/text/input/internal/j3$c;", "mutationPolicy", "Ln0/r2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln0/r2;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.j3$c$b, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC53489r2<NonMeasureInputs> m9518a() {
                return NonMeasureInputs.f12780f;
            }

            public Companion() {
            }
        }

        public NonMeasureInputs(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextStyle textStyle, boolean z14, boolean z15) {
            this.textFieldState = transformedTextFieldState;
            this.textStyle = textStyle;
            this.singleLine = z14;
            this.softWrap = z15;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getSingleLine() {
            return this.singleLine;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getSoftWrap() {
            return this.softWrap;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TransformedTextFieldState getTextFieldState() {
            return this.textFieldState;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final TextStyle getTextStyle() {
            return this.textStyle;
        }

        @NotNull
        public String toString() {
            return "NonMeasureInputs(textFieldState=" + this.textFieldState + ", textStyle=" + this.textStyle + ", singleLine=" + this.singleLine + ", softWrap=" + this.softWrap + ')';
        }
    }

    @NotNull
    /* renamed from: A */
    public final TextLayoutResult m9468A(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC7402n.b fontFamilyResolver, long constraints) {
        MeasureInputs measureInputs = new MeasureInputs(density, layoutDirection, fontFamilyResolver, constraints, null);
        m9470C(measureInputs);
        NonMeasureInputs nonMeasureInputsM9475s = m9475s();
        if (nonMeasureInputsM9475s != null) {
            return m9476v(nonMeasureInputsM9475s, measureInputs);
        }
        throw new IllegalStateException("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
    }

    /* renamed from: B */
    public final C81427q0 m9469B(MeasureInputs measureInputs) {
        C81427q0 c81427q0 = this.textMeasurer;
        if (c81427q0 != null) {
            return c81427q0;
        }
        C81427q0 c81427q02 = new C81427q0(measureInputs.getFontFamilyResolver(), measureInputs.getDensity(), measureInputs.getLayoutDirection(), 1);
        this.textMeasurer = c81427q02;
        return c81427q02;
    }

    /* renamed from: C */
    public final void m9470C(MeasureInputs measureInputs) {
        this.measureInputs.setValue(measureInputs);
    }

    /* renamed from: D */
    public final void m9471D(NonMeasureInputs nonMeasureInputs) {
        this.nonMeasureInputs.setValue(nonMeasureInputs);
    }

    /* renamed from: E */
    public final void m9472E(@NotNull TransformedTextFieldState textFieldState, @NotNull TextStyle textStyle, boolean singleLine, boolean softWrap) {
        m9471D(new NonMeasureInputs(textFieldState, textStyle, singleLine, softWrap));
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.record;
    }

    /* renamed from: l */
    public final TextLayoutResult m9473l(C5808d visualText, NonMeasureInputs nonMeasureInputs, MeasureInputs measureInputs) {
        C81427q0 c81427q0M9469B = m9469B(measureInputs);
        C81400d.a aVar = new C81400d.a(0, 1, null);
        aVar.m257448g(visualText.toString());
        if (visualText.getComposition() != null) {
            aVar.m257444c(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61439, null), C81433t0.m257765l(visualText.getComposition().getPackedValue()), C81433t0.m257764k(visualText.getComposition().getPackedValue()));
        }
        return C81427q0.m257742d(c81427q0M9469B, aVar.m257458q(), nonMeasureInputs.getTextStyle(), 0, nonMeasureInputs.getSoftWrap(), nonMeasureInputs.getSingleLine() ? 1 : Integer.MAX_VALUE, null, measureInputs.getConstraints(), measureInputs.getLayoutDirection(), measureInputs.getDensity(), measureInputs.getFontFamilyResolver(), false, 1060, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final MeasureInputs m9474m() {
        return (MeasureInputs) this.measureInputs.getValue();
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
        this.record = (CacheRecord) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final NonMeasureInputs m9475s() {
        return (NonMeasureInputs) this.nonMeasureInputs.getValue();
    }

    /* renamed from: v */
    public final TextLayoutResult m9476v(NonMeasureInputs nonMeasureInputs, MeasureInputs measureInputs) {
        CharSequence visualText;
        C5808d c5808dM9143l = nonMeasureInputs.getTextFieldState().m9143l();
        CacheRecord cacheRecord = (CacheRecord) C84461p.m265818F(this.record);
        TextLayoutResult layoutResult = cacheRecord.getLayoutResult();
        if (layoutResult != null && (visualText = cacheRecord.getVisualText()) != null && C41405k.m130416u(visualText, c5808dM9143l) && Intrinsics.m123810e(cacheRecord.getComposition(), c5808dM9143l.getComposition()) && cacheRecord.getSingleLine() == nonMeasureInputs.getSingleLine() && cacheRecord.getSoftWrap() == nonMeasureInputs.getSoftWrap() && cacheRecord.getLayoutDirection() == measureInputs.getLayoutDirection() && cacheRecord.getDensityValue() == measureInputs.getDensity().getDensity() && cacheRecord.getFontScale() == measureInputs.getDensity().getFontScale() && C42753b.m134721f(cacheRecord.getConstraints(), measureInputs.getConstraints()) && Intrinsics.m123810e(cacheRecord.getFontFamilyResolver(), measureInputs.getFontFamilyResolver()) && !layoutResult.getMultiParagraph().getIntrinsics().mo77984a()) {
            TextStyle textStyle = cacheRecord.getTextStyle();
            boolean zM257804H = textStyle != null ? textStyle.m257804H(nonMeasureInputs.getTextStyle()) : false;
            TextStyle textStyle2 = cacheRecord.getTextStyle();
            boolean zM257803G = textStyle2 != null ? textStyle2.m257803G(nonMeasureInputs.getTextStyle()) : false;
            if (zM257804H && zM257803G) {
                return layoutResult;
            }
            if (zM257804H) {
                return TextLayoutResult.m257685b(layoutResult, new TextLayoutInput(layoutResult.getLayoutInput().getText(), nonMeasureInputs.getTextStyle(), layoutResult.getLayoutInput().m257681g(), layoutResult.getLayoutInput().getMaxLines(), layoutResult.getLayoutInput().getSoftWrap(), layoutResult.getLayoutInput().getOverflow(), layoutResult.getLayoutInput().getDensity(), layoutResult.getLayoutInput().getLayoutDirection(), layoutResult.getLayoutInput().getFontFamilyResolver(), layoutResult.getLayoutInput().getConstraints(), (DefaultConstructorMarker) null), 0L, 2, null);
            }
        }
        TextLayoutResult textLayoutResultM9473l = m9473l(c5808dM9143l, nonMeasureInputs, measureInputs);
        if (!Intrinsics.m123810e(textLayoutResultM9473l, layoutResult)) {
            AbstractC84454k abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
            if (!abstractC84454kM265767c.mo265718i()) {
                CacheRecord cacheRecord2 = this.record;
                synchronized (C84461p.m265821I()) {
                    CacheRecord cacheRecord3 = (CacheRecord) C84461p.m265854h0(cacheRecord2, this, abstractC84454kM265767c);
                    cacheRecord3.m9481D(c5808dM9143l);
                    cacheRecord3.m9495t(c5808dM9143l.getComposition());
                    cacheRecord3.m9478A(nonMeasureInputs.getSingleLine());
                    cacheRecord3.m9479B(nonMeasureInputs.getSoftWrap());
                    cacheRecord3.m9480C(nonMeasureInputs.getTextStyle());
                    cacheRecord3.m9500y(measureInputs.getLayoutDirection());
                    cacheRecord3.m9497v(measureInputs.getDensityValue());
                    cacheRecord3.m9499x(measureInputs.getFontScale());
                    cacheRecord3.m9496u(measureInputs.getConstraints());
                    cacheRecord3.m9498w(measureInputs.getFontFamilyResolver());
                    cacheRecord3.m9501z(textLayoutResultM9473l);
                    Unit unit = Unit.f159932a;
                }
                C84461p.m265829Q(abstractC84454kM265767c, this);
                return textLayoutResultM9473l;
            }
        }
        return textLayoutResultM9473l;
    }

    @Override // kotlin.InterfaceC53426d3
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public TextLayoutResult getValue() {
        MeasureInputs measureInputsM9474m;
        NonMeasureInputs nonMeasureInputsM9475s = m9475s();
        if (nonMeasureInputsM9475s == null || (measureInputsM9474m = m9474m()) == null) {
            return null;
        }
        return m9476v(nonMeasureInputsM9475s, measureInputsM9474m);
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 mergeRecords(@NotNull AbstractC84451i0 previous, @NotNull AbstractC84451i0 current, @NotNull AbstractC84451i0 applied) {
        return applied;
    }
}
