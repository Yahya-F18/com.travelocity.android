package com.expedia.bookings.data.sdui.element;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUIButton.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIButtonAttributes;", "", "Lcom/expedia/bookings/data/sdui/element/ButtonSize;", "size", "Lcom/expedia/bookings/data/sdui/element/ButtonWidth;", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(Lcom/expedia/bookings/data/sdui/element/ButtonSize;Lcom/expedia/bookings/data/sdui/element/ButtonWidth;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/element/ButtonSize;Lcom/expedia/bookings/data/sdui/element/ButtonWidth;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/element/SDUIButtonAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/element/ButtonSize;", "component2", "()Lcom/expedia/bookings/data/sdui/element/ButtonWidth;", "copy", "(Lcom/expedia/bookings/data/sdui/element/ButtonSize;Lcom/expedia/bookings/data/sdui/element/ButtonWidth;)Lcom/expedia/bookings/data/sdui/element/SDUIButtonAttributes;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/element/ButtonSize;", "getSize", "Lcom/expedia/bookings/data/sdui/element/ButtonWidth;", "getWidth", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIButtonAttributes {

    @NotNull
    private final ButtonSize size;

    @NotNull
    private final ButtonWidth width;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {C66234j0.m207739b("com.expedia.bookings.data.sdui.element.ButtonSize", ButtonSize.values()), C66234j0.m207739b("com.expedia.bookings.data.sdui.element.ButtonWidth", ButtonWidth.values())};

    /* compiled from: SDUIButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIButtonAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/element/SDUIButtonAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIButtonAttributes> serializer() {
            return SDUIButtonAttributes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIButtonAttributes(int i14, ButtonSize buttonSize, ButtonWidth buttonWidth, C66281s2 c66281s2) {
        if (2 != (i14 & 2)) {
            C66206d2.m207664a(i14, 2, SDUIButtonAttributes$$serializer.INSTANCE.getDescriptor());
        }
        if ((i14 & 1) == 0) {
            this.size = ButtonSize.MEDIUM;
        } else {
            this.size = buttonSize;
        }
        this.width = buttonWidth;
    }

    public static /* synthetic */ SDUIButtonAttributes copy$default(SDUIButtonAttributes sDUIButtonAttributes, ButtonSize buttonSize, ButtonWidth buttonWidth, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            buttonSize = sDUIButtonAttributes.size;
        }
        if ((i14 & 2) != 0) {
            buttonWidth = sDUIButtonAttributes.width;
        }
        return sDUIButtonAttributes.copy(buttonSize, buttonWidth);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIButtonAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.size != ButtonSize.MEDIUM) {
            output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.size);
        }
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.width);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ButtonSize getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ButtonWidth getWidth() {
        return this.width;
    }

    @NotNull
    public final SDUIButtonAttributes copy(@NotNull ButtonSize size, @NotNull ButtonWidth width) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(width, "width");
        return new SDUIButtonAttributes(size, width);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIButtonAttributes)) {
            return false;
        }
        SDUIButtonAttributes sDUIButtonAttributes = (SDUIButtonAttributes) other;
        return this.size == sDUIButtonAttributes.size && this.width == sDUIButtonAttributes.width;
    }

    @NotNull
    public final ButtonSize getSize() {
        return this.size;
    }

    @NotNull
    public final ButtonWidth getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (this.size.hashCode() * 31) + this.width.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIButtonAttributes(size=" + this.size + ", width=" + this.width + ")";
    }

    public SDUIButtonAttributes(@NotNull ButtonSize size, @NotNull ButtonWidth width) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(width, "width");
        this.size = size;
        this.width = width;
    }

    public /* synthetic */ SDUIButtonAttributes(ButtonSize buttonSize, ButtonWidth buttonWidth, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? ButtonSize.MEDIUM : buttonSize, buttonWidth);
    }
}
