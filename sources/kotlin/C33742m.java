package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C33740l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavDestinationBuilder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u001c\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014R.\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u000b\u0010\u001aR,\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0016\u0010\u001e¨\u0006 "}, m122960d2 = {"Li7/m;", "", "<init>", "()V", "Li7/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/l;", "Li7/l$a;", "Li7/l$a;", "builder", "Li7/g0;", "b", "Li7/g0;", "_type", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getNullable", "()Z", "(Z)V", "nullable", "d", "Ljava/lang/Object;", "getDefaultValue", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "defaultValue", "getType", "()Li7/g0;", "(Li7/g0;)V", "type", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.m */
/* loaded from: classes12.dex */
public final class C33742m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C33740l.a builder = new C33740l.a();

    /* renamed from: b, reason: from kotlin metadata */
    public AbstractC33731g0<?> _type;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean nullable;

    /* renamed from: d, reason: from kotlin metadata */
    public Object defaultValue;

    @NotNull
    /* renamed from: a */
    public final C33740l m100202a() {
        return this.builder.m100187a();
    }

    /* renamed from: b */
    public final void m100203b(Object obj) {
        this.defaultValue = obj;
        this.builder.m100188b(obj);
    }

    /* renamed from: c */
    public final void m100204c(boolean z14) {
        this.nullable = z14;
        this.builder.m100189c(z14);
    }

    /* renamed from: d */
    public final void m100205d(@NotNull AbstractC33731g0<?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._type = value;
        this.builder.m100190d(value);
    }
}
