package p666v8;

import androidx.work.AbstractC4957v;
import androidx.work.EnumC4958w;
import androidx.work.impl.constraints.trackers.AbstractC4928g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p635u8.NetworkState;
import p731x8.C81815u;

/* compiled from: ContraintControllers.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lv8/f;", "Lv8/c;", "Lu8/c;", "Landroidx/work/impl/constraints/trackers/g;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/g;)V", "Lx8/u;", "workSpec", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx8/u;)Z", "value", "g", "(Lu8/c;)Z", "", "b", "I", "()I", "reason", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v8.f */
/* loaded from: classes12.dex */
public final class C77355f extends AbstractC77352c<NetworkState> {

    /* renamed from: d */
    @NotNull
    public static final String f314304d;

    /* renamed from: b, reason: from kotlin metadata */
    public final int reason;

    static {
        String strM23600i = AbstractC4957v.m23600i("NetworkNotRoamingCtrlr");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f314304d = strM23600i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C77355f(@NotNull AbstractC4928g<NetworkState> tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.reason = 7;
    }

    @Override // p666v8.AbstractC77352c
    /* renamed from: b, reason: from getter */
    public int getReason() {
        return this.reason;
    }

    @Override // p666v8.AbstractC77352c
    /* renamed from: c */
    public boolean mo242680c(@NotNull C81815u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.constraints.getRequiredNetworkType() == EnumC4958w.NOT_ROAMING;
    }

    @Override // p666v8.AbstractC77352c
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean mo242681d(@NotNull NetworkState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (value.getIsConnected() && value.getIsNotRoaming()) ? false : true;
    }
}
