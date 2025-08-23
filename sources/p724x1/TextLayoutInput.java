package p724x1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.InterfaceC7400m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;

/* compiled from: TextLayoutResult.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bBe\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010!R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001d\u0010\u000f\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b7\u0010!R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u00108\u001a\u0004\b)\u00109R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b1\u0010;R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b+\u0010<\u001a\u0004\b-\u0010=R\u001d\u0010\u0019\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010>\u001a\u0004\b%\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006C"}, m122960d2 = {"Lx1/n0;", "", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "", "maxLines", "", "softWrap", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lc2/m$b;", "resourceLoader", "Lc2/n$b;", "fontFamilyResolver", "Ll2/b;", "constraints", "<init>", "(Lx1/d;Lx1/v0;Ljava/util/List;IZILl2/d;Ll2/t;Lc2/m$b;Lc2/n$b;J)V", "(Lx1/d;Lx1/v0;Ljava/util/List;IZILl2/d;Ll2/t;Lc2/n$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "j", "()Lx1/d;", "b", "Lx1/v0;", "i", "()Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "g", "()Ljava/util/List;", "d", "I", "e", "Z", "h", "()Z", PhoneLaunchActivity.TAG, "Ll2/d;", "()Ll2/d;", "Ll2/t;", "()Ll2/t;", "Lc2/n$b;", "()Lc2/n$b;", "J", "()J", "k", "Lc2/m$b;", "_developerSuppliedResourceLoader", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.n0, reason: from toString */
/* loaded from: classes.dex */
public final class TextLayoutInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C81400d text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle style;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<C81400d.Range<Placeholder>> placeholders;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxLines;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean softWrap;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int overflow;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC42771t layoutDirection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC7402n.b fontFamilyResolver;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final long constraints;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC7400m.b _developerSuppliedResourceLoader;

    public /* synthetic */ TextLayoutInput(C81400d c81400d, TextStyle c81437v0, List list, int i14, boolean z14, int i15, InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, AbstractC7402n.b bVar, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, c81437v0, list, i14, z14, i15, interfaceC42755d, enumC42771t, bVar, j14);
    }

    /* renamed from: a, reason: from getter */
    public final long getConstraints() {
        return this.constraints;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC7402n.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC42771t getLayoutDirection() {
        return this.layoutDirection;
    }

    /* renamed from: e, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextLayoutInput)) {
            return false;
        }
        TextLayoutInput textLayoutInput = (TextLayoutInput) other;
        return Intrinsics.m123810e(this.text, textLayoutInput.text) && Intrinsics.m123810e(this.style, textLayoutInput.style) && Intrinsics.m123810e(this.placeholders, textLayoutInput.placeholders) && this.maxLines == textLayoutInput.maxLines && this.softWrap == textLayoutInput.softWrap && C33529t.m99599g(this.overflow, textLayoutInput.overflow) && Intrinsics.m123810e(this.density, textLayoutInput.density) && this.layoutDirection == textLayoutInput.layoutDirection && Intrinsics.m123810e(this.fontFamilyResolver, textLayoutInput.fontFamilyResolver) && C42753b.m134721f(this.constraints, textLayoutInput.constraints);
    }

    /* renamed from: f, reason: from getter */
    public final int getOverflow() {
        return this.overflow;
    }

    @NotNull
    /* renamed from: g */
    public final List<C81400d.Range<Placeholder>> m257681g() {
        return this.placeholders;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getSoftWrap() {
        return this.softWrap;
    }

    public int hashCode() {
        return (((((((((((((((((this.text.hashCode() * 31) + this.style.hashCode()) * 31) + this.placeholders.hashCode()) * 31) + this.maxLines) * 31) + Boolean.hashCode(this.softWrap)) * 31) + C33529t.m99600h(this.overflow)) * 31) + this.density.hashCode()) * 31) + this.layoutDirection.hashCode()) * 31) + this.fontFamilyResolver.hashCode()) * 31) + C42753b.m134730o(this.constraints);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final C81400d getText() {
        return this.text;
    }

    @NotNull
    public String toString() {
        return "TextLayoutInput(text=" + ((Object) this.text) + ", style=" + this.style + ", placeholders=" + this.placeholders + ", maxLines=" + this.maxLines + ", softWrap=" + this.softWrap + ", overflow=" + ((Object) C33529t.m99601i(this.overflow)) + ", density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", fontFamilyResolver=" + this.fontFamilyResolver + ", constraints=" + ((Object) C42753b.m134732q(this.constraints)) + ')';
    }

    public TextLayoutInput(C81400d c81400d, TextStyle c81437v0, List<C81400d.Range<Placeholder>> list, int i14, boolean z14, int i15, InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, InterfaceC7400m.b bVar, AbstractC7402n.b bVar2, long j14) {
        this.text = c81400d;
        this.style = c81437v0;
        this.placeholders = list;
        this.maxLines = i14;
        this.softWrap = z14;
        this.overflow = i15;
        this.density = interfaceC42755d;
        this.layoutDirection = enumC42771t;
        this.fontFamilyResolver = bVar2;
        this.constraints = j14;
        this._developerSuppliedResourceLoader = bVar;
    }

    public TextLayoutInput(C81400d c81400d, TextStyle c81437v0, List<C81400d.Range<Placeholder>> list, int i14, boolean z14, int i15, InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, AbstractC7402n.b bVar, long j14) {
        this(c81400d, c81437v0, list, i14, z14, i15, interfaceC42755d, enumC42771t, (InterfaceC7400m.b) null, bVar, j14);
    }
}
