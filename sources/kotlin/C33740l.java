package kotlin;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavArgument.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u001bB3\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\u001e\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Li7/l;", "", "Li7/g0;", "type", "", "isNullable", "defaultValue", "defaultValuePresent", "<init>", "(Li7/g0;ZLjava/lang/Object;Z)V", "", "name", "Landroid/os/Bundle;", "bundle", "", "d", "(Ljava/lang/String;Landroid/os/Bundle;)V", "e", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Li7/g0;", "()Li7/g0;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "isDefaultValuePresent", "Ljava/lang/Object;", "getDefaultValue", "()Ljava/lang/Object;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.l */
/* loaded from: classes12.dex */
public final class C33740l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC33731g0<Object> type;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isNullable;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isDefaultValuePresent;

    /* renamed from: d, reason: from kotlin metadata */
    public final Object defaultValue;

    /* compiled from: NavArgument.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Li7/l$a;", "", "<init>", "()V", "T", "Li7/g0;", "type", "d", "(Li7/g0;)Li7/l$a;", "", "isNullable", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Li7/l$a;", "defaultValue", "b", "(Ljava/lang/Object;)Li7/l$a;", "Li7/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/l;", "Li7/g0;", "Z", "Ljava/lang/Object;", "defaultValuePresent", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.l$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public AbstractC33731g0<Object> type;

        /* renamed from: b, reason: from kotlin metadata */
        public boolean isNullable;

        /* renamed from: c, reason: from kotlin metadata */
        public Object defaultValue;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean defaultValuePresent;

        @NotNull
        /* renamed from: a */
        public final C33740l m100187a() {
            AbstractC33731g0<Object> abstractC33731g0M100136c = this.type;
            if (abstractC33731g0M100136c == null) {
                abstractC33731g0M100136c = AbstractC33731g0.INSTANCE.m100136c(this.defaultValue);
            }
            return new C33740l(abstractC33731g0M100136c, this.isNullable, this.defaultValue, this.defaultValuePresent);
        }

        @NotNull
        /* renamed from: b */
        public final a m100188b(Object defaultValue) {
            this.defaultValue = defaultValue;
            this.defaultValuePresent = true;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m100189c(boolean isNullable) {
            this.isNullable = isNullable;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final <T> a m100190d(@NotNull AbstractC33731g0<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            return this;
        }
    }

    public C33740l(@NotNull AbstractC33731g0<Object> type, boolean z14, Object obj, boolean z15) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!type.getIsNullableAllowed() && z14) {
            throw new IllegalArgumentException((type.getName() + " does not allow nullable values").toString());
        }
        if (!z14 && z15 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.getName() + " has null value but is not nullable.").toString());
        }
        this.type = type;
        this.isNullable = z14;
        this.defaultValue = obj;
        this.isDefaultValuePresent = z15;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC33731g0<Object> m100182a() {
        return this.type;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsDefaultValuePresent() {
        return this.isDefaultValuePresent;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsNullable() {
        return this.isNullable;
    }

    /* renamed from: d */
    public final void m100185d(@NotNull String name, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.isDefaultValuePresent) {
            this.type.mo100100f(bundle, name, this.defaultValue);
        }
    }

    /* renamed from: e */
    public final boolean m100186e(@NotNull String name, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!this.isNullable && bundle.containsKey(name) && bundle.get(name) == null) {
            return false;
        }
        try {
            this.type.mo100095a(bundle, name);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && Intrinsics.m123810e(C33740l.class, other.getClass())) {
            C33740l c33740l = (C33740l) other;
            if (this.isNullable != c33740l.isNullable || this.isDefaultValuePresent != c33740l.isDefaultValuePresent || !Intrinsics.m123810e(this.type, c33740l.type)) {
                return false;
            }
            Object obj = this.defaultValue;
            if (obj != null) {
                return Intrinsics.m123810e(obj, c33740l.defaultValue);
            }
            if (c33740l.defaultValue == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + (this.isNullable ? 1 : 0)) * 31) + (this.isDefaultValuePresent ? 1 : 0)) * 31;
        Object obj = this.defaultValue;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(C33740l.class.getSimpleName());
        sb4.append(" Type: " + this.type);
        sb4.append(" Nullable: " + this.isNullable);
        if (this.isDefaultValuePresent) {
            sb4.append(" DefaultValue: " + this.defaultValue);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
