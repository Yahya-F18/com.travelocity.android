package jf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lf3.AbstractC43826c;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamInteractionAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Ljf3/b;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Ljf3/b$a;", "Ljf3/b$b;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jf3.b */
/* loaded from: classes6.dex */
public abstract class AbstractC36591b {
    public /* synthetic */ AbstractC36591b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC36591b() {
    }

    /* compiled from: EGDSTeamInteractionAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ljf3/b$a;", "Ljf3/b;", "Llf3/c;", "elementType", "Ljf3/c;", "actionOrigin", "<init>", "(Llf3/c;Ljf3/c;)V", "(Llf3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llf3/c;", "b", "()Llf3/c;", "Ljf3/c;", "()Ljf3/c;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jf3.b$a, reason: from toString */
    public static final /* data */ class OnClick extends AbstractC36591b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC43826c elementType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC36592c actionOrigin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClick(@NotNull AbstractC43826c elementType, @NotNull EnumC36592c actionOrigin) {
            super(null);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            Intrinsics.checkNotNullParameter(actionOrigin, "actionOrigin");
            this.elementType = elementType;
            this.actionOrigin = actionOrigin;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC36592c getActionOrigin() {
            return this.actionOrigin;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AbstractC43826c getElementType() {
            return this.elementType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClick)) {
                return false;
            }
            OnClick onClick = (OnClick) other;
            return Intrinsics.m123810e(this.elementType, onClick.elementType) && this.actionOrigin == onClick.actionOrigin;
        }

        public int hashCode() {
            return (this.elementType.hashCode() * 31) + this.actionOrigin.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnClick(elementType=" + this.elementType + ", actionOrigin=" + this.actionOrigin + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OnClick(@NotNull AbstractC43826c elementType) {
            this(elementType, EnumC36592c.f140383d);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
        }
    }

    /* compiled from: EGDSTeamInteractionAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0015\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ljf3/b$b;", "Ljf3/b;", "", "value", "Ljf3/c;", "actionOrigin", "<init>", "(Ljava/lang/String;Ljf3/c;)V", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getValue", "b", "Ljf3/c;", "getActionOrigin", "()Ljf3/c;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jf3.b$b, reason: from toString */
    public static final /* data */ class OnSurfaceClick extends AbstractC36591b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC36592c actionOrigin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnSurfaceClick(String str, @NotNull EnumC36592c actionOrigin) {
            super(null);
            Intrinsics.checkNotNullParameter(actionOrigin, "actionOrigin");
            this.value = str;
            this.actionOrigin = actionOrigin;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSurfaceClick)) {
                return false;
            }
            OnSurfaceClick onSurfaceClick = (OnSurfaceClick) other;
            return Intrinsics.m123810e(this.value, onSurfaceClick.value) && this.actionOrigin == onSurfaceClick.actionOrigin;
        }

        public int hashCode() {
            String str = this.value;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.actionOrigin.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSurfaceClick(value=" + this.value + ", actionOrigin=" + this.actionOrigin + ")";
        }

        public /* synthetic */ OnSurfaceClick(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str);
        }

        public OnSurfaceClick(String str) {
            this(str, EnumC36592c.f140383d);
        }
    }
}
