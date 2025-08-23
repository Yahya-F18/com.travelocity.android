package xb3;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSButtonIconType.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000e2\u00020\u0001:\u0005\b\n\u000e\u000f\u0010B!\b\u0004\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0001\u0004\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m122960d2 = {"Lxb3/f;", "", "", CarConstants.KEY_DRAWABLE, "", "contentDescription", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lxb3/f$b;", "Lxb3/f$c;", "Lxb3/f$d;", "Lxb3/f$e;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xb3.f */
/* loaded from: classes7.dex */
public abstract class AbstractC82436f {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Integer drawable;

    /* renamed from: b, reason: from kotlin metadata */
    public final String contentDescription;

    /* compiled from: EGDSButtonIconType.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lxb3/f$a;", "", "<init>", "()V", "", "ordinal", CarConstants.KEY_DRAWABLE, "Lxb3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/Integer;)Lxb3/f;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xb3.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: a */
        public final AbstractC82436f m260405a(int ordinal, Integer drawable) {
            if (drawable == null) {
                return d.f340245d;
            }
            int i14 = 2;
            return ordinal == 1 ? new Leading(drawable.intValue(), null, i14, 0 == true ? 1 : 0) : ordinal == 2 ? new Trailing(drawable.intValue(), 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0) : ordinal == 3 ? new IconOnly(drawable.intValue(), 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0) : d.f340245d;
        }

        public Companion() {
        }
    }

    /* compiled from: EGDSButtonIconType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, m122960d2 = {"Lxb3/f$b;", "Lxb3/f;", "", CarConstants.KEY_DRAWABLE, "", "contentDescription", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", "b", "()Ljava/lang/Integer;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xb3.f$b, reason: from toString */
    public static final /* data */ class IconOnly extends AbstractC82436f {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int drawable;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String contentDescription;

        public /* synthetic */ IconOnly(int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : str);
        }

        @Override // xb3.AbstractC82436f
        /* renamed from: a, reason: from getter */
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Override // xb3.AbstractC82436f
        @NotNull
        /* renamed from: b */
        public Integer getDrawable() {
            return Integer.valueOf(this.drawable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IconOnly)) {
                return false;
            }
            IconOnly iconOnly = (IconOnly) other;
            return this.drawable == iconOnly.drawable && Intrinsics.m123810e(this.contentDescription, iconOnly.contentDescription);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.drawable) * 31;
            String str = this.contentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "IconOnly(drawable=" + this.drawable + ", contentDescription=" + this.contentDescription + ")";
        }

        public IconOnly(int i14, String str) {
            super(Integer.valueOf(i14), str, null);
            this.drawable = i14;
            this.contentDescription = str;
        }
    }

    /* compiled from: EGDSButtonIconType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, m122960d2 = {"Lxb3/f$c;", "Lxb3/f;", "", CarConstants.KEY_DRAWABLE, "", "contentDescription", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", "b", "()Ljava/lang/Integer;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xb3.f$c, reason: from toString */
    public static final /* data */ class Leading extends AbstractC82436f {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int drawable;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String contentDescription;

        public /* synthetic */ Leading(int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : str);
        }

        @Override // xb3.AbstractC82436f
        /* renamed from: a, reason: from getter */
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Override // xb3.AbstractC82436f
        @NotNull
        /* renamed from: b */
        public Integer getDrawable() {
            return Integer.valueOf(this.drawable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Leading)) {
                return false;
            }
            Leading leading = (Leading) other;
            return this.drawable == leading.drawable && Intrinsics.m123810e(this.contentDescription, leading.contentDescription);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.drawable) * 31;
            String str = this.contentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Leading(drawable=" + this.drawable + ", contentDescription=" + this.contentDescription + ")";
        }

        public Leading(int i14, String str) {
            super(Integer.valueOf(i14), str, null);
            this.drawable = i14;
            this.contentDescription = str;
        }
    }

    /* compiled from: EGDSButtonIconType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxb3/f$d;", "Lxb3/f;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xb3.f$d */
    public static final class d extends AbstractC82436f {

        /* renamed from: d */
        @NotNull
        public static final d f340245d = new d();

        /* JADX WARN: Multi-variable type inference failed */
        public d() {
            super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: EGDSButtonIconType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, m122960d2 = {"Lxb3/f$e;", "Lxb3/f;", "", CarConstants.KEY_DRAWABLE, "", "contentDescription", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", "b", "()Ljava/lang/Integer;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xb3.f$e, reason: from toString */
    public static final /* data */ class Trailing extends AbstractC82436f {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int drawable;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String contentDescription;

        public /* synthetic */ Trailing(int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i15 & 2) != 0 ? null : str);
        }

        @Override // xb3.AbstractC82436f
        /* renamed from: a, reason: from getter */
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Override // xb3.AbstractC82436f
        @NotNull
        /* renamed from: b */
        public Integer getDrawable() {
            return Integer.valueOf(this.drawable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trailing)) {
                return false;
            }
            Trailing trailing = (Trailing) other;
            return this.drawable == trailing.drawable && Intrinsics.m123810e(this.contentDescription, trailing.contentDescription);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.drawable) * 31;
            String str = this.contentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Trailing(drawable=" + this.drawable + ", contentDescription=" + this.contentDescription + ")";
        }

        public Trailing(int i14, String str) {
            super(Integer.valueOf(i14), str, null);
            this.drawable = i14;
            this.contentDescription = str;
        }
    }

    public /* synthetic */ AbstractC82436f(Integer num, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str);
    }

    /* renamed from: a, reason: from getter */
    public String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public Integer getDrawable() {
        return this.drawable;
    }

    public AbstractC82436f(Integer num, String str) {
        this.drawable = num;
        this.contentDescription = str;
    }

    public /* synthetic */ AbstractC82436f(Integer num, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : str, null);
    }
}
