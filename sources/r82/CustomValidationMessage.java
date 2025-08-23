package r82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uj1;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomValidations.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lr82/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/uj1;", "theme", "<init>", "(Ljava/lang/String;Lmd0/uj1;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/uj1;", "Lmd3/c;", "Lmd3/c;", "()Lmd3/c;", "textTheme", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r82.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CustomValidationMessage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final uj1 theme;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC52075c textTheme;

    /* compiled from: CustomValidations.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r82.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f254708a;

        static {
            int[] iArr = new int[uj1.values().length];
            try {
                iArr[uj1.f202259g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uj1.f202260h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[uj1.f202261i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f254708a = iArr;
        }
    }

    public CustomValidationMessage(@NotNull String text, @NotNull uj1 theme) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.text = text;
        this.theme = theme;
        int i14 = a.f254708a[theme.ordinal()];
        this.textTheme = i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC52075c.f208134e : EnumC52075c.f208137h : EnumC52075c.f208136g : EnumC52075c.f208137h;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC52075c getTextTheme() {
        return this.textTheme;
    }

    /* renamed from: c */
    public final boolean m198684c() {
        return this.textTheme == EnumC52075c.f208136g;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomValidationMessage)) {
            return false;
        }
        CustomValidationMessage customValidationMessage = (CustomValidationMessage) other;
        return Intrinsics.m123810e(this.text, customValidationMessage.text) && this.theme == customValidationMessage.theme;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomValidationMessage(text=" + this.text + ", theme=" + this.theme + ")";
    }
}
