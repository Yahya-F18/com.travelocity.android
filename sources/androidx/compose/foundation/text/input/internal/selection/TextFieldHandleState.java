package androidx.compose.foundation.text.input.internal.selection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.EnumC33518i;

/* compiled from: TextFieldHandleState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0080\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "", "", "visible", "Ld1/g;", "position", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "handlesCrossed", "<init>", "(ZJLi2/i;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "e", "()Z", "b", "J", "d", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li2/i;", "()Li2/i;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class TextFieldHandleState {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final TextFieldHandleState f12848f = new TextFieldHandleState(false, C21061g.INSTANCE.m61907b(), EnumC33518i.Ltr, false, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean visible;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long position;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC33518i direction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean handlesCrossed;

    /* compiled from: TextFieldHandleState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "Hidden", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TextFieldHandleState m9623a() {
            return TextFieldHandleState.f12848f;
        }

        public Companion() {
        }
    }

    public /* synthetic */ TextFieldHandleState(boolean z14, long j14, EnumC33518i enumC33518i, boolean z15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, j14, enumC33518i, z15);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC33518i getDirection() {
        return this.direction;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHandlesCrossed() {
        return this.handlesCrossed;
    }

    /* renamed from: d, reason: from getter */
    public final long getPosition() {
        return this.position;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextFieldHandleState)) {
            return false;
        }
        TextFieldHandleState textFieldHandleState = (TextFieldHandleState) other;
        return this.visible == textFieldHandleState.visible && C21061g.m61893j(this.position, textFieldHandleState.position) && this.direction == textFieldHandleState.direction && this.handlesCrossed == textFieldHandleState.handlesCrossed;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.visible) * 31) + C21061g.m61898o(this.position)) * 31) + this.direction.hashCode()) * 31) + Boolean.hashCode(this.handlesCrossed);
    }

    @NotNull
    public String toString() {
        return "TextFieldHandleState(visible=" + this.visible + ", position=" + ((Object) C21061g.m61903t(this.position)) + ", direction=" + this.direction + ", handlesCrossed=" + this.handlesCrossed + ')';
    }

    public TextFieldHandleState(boolean z14, long j14, EnumC33518i enumC33518i, boolean z15) {
        this.visible = z14;
        this.position = j14;
        this.direction = enumC33518i;
        this.handlesCrossed = z15;
    }
}
