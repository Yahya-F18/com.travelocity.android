package mf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewScopeInstrumentationType.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmf0/d;", "", "Lmf0/a;", "<init>", "(Ljava/lang/String;I)V", "Lmf0/b;", "d", "Lmf0/b;", "getKey", "()Lmf0/b;", Element.JSON_PROPERTY_KEY, "e", PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: mf0.d */
/* loaded from: classes17.dex */
public enum EnumC52160d implements InterfaceC52157a {
    MANUAL,
    COMPOSE,
    ACTIVITY,
    FRAGMENT;


    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC52158b key = EnumC52158b.VIEW_SCOPE_INSTRUMENTATION_TYPE;

    EnumC52160d() {
    }

    @Override // mf0.InterfaceC52157a
    @NotNull
    public EnumC52158b getKey() {
        return this.key;
    }
}
