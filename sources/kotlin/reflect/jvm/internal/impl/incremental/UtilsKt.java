package kotlin.reflect.jvm.internal.impl.incremental;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LocationInfo;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: utils.kt */
/* loaded from: classes11.dex */
public final class UtilsKt {
    /* renamed from: a */
    public static final void m125461a(@NotNull LookupTracker lookupTracker, @NotNull LookupLocation from, @NotNull ClassDescriptor scopeOwner, @NotNull Name name) {
        LocationInfo locationInfoMo125465b;
        Intrinsics.checkNotNullParameter(lookupTracker, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        if (lookupTracker == LookupTracker.DO_NOTHING.f161462a || (locationInfoMo125465b = from.mo125465b()) == null) {
            return;
        }
        Position position = lookupTracker.mo125466a() ? locationInfoMo125465b.getPosition() : Position.f161488f.m125470a();
        String strM125464a = locationInfoMo125465b.m125464a();
        String strM127864b = DescriptorUtils.m128609m(scopeOwner).m127864b();
        Intrinsics.checkNotNullExpressionValue(strM127864b, "asString(...)");
        ScopeKind scopeKind = ScopeKind.f161493e;
        String strM127888b = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        lookupTracker.mo125467b(strM125464a, position, strM127864b, scopeKind, strM127888b);
    }

    /* renamed from: b */
    public static final void m125462b(@NotNull LookupTracker lookupTracker, @NotNull LookupLocation from, @NotNull PackageFragmentDescriptor scopeOwner, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(lookupTracker, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(scopeOwner, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        String strM127853b = scopeOwner.mo124932e().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        String strM127888b = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        m125463c(lookupTracker, from, strM127853b, strM127888b);
    }

    /* renamed from: c */
    public static final void m125463c(@NotNull LookupTracker lookupTracker, @NotNull LookupLocation from, @NotNull String packageFqName, @NotNull String name) {
        LocationInfo locationInfoMo125465b;
        Intrinsics.checkNotNullParameter(lookupTracker, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        if (lookupTracker == LookupTracker.DO_NOTHING.f161462a || (locationInfoMo125465b = from.mo125465b()) == null) {
            return;
        }
        lookupTracker.mo125467b(locationInfoMo125465b.m125464a(), lookupTracker.mo125466a() ? locationInfoMo125465b.getPosition() : Position.f161488f.m125470a(), packageFqName, ScopeKind.f161492d, name);
    }
}
