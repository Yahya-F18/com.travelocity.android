package wp3;

import com.google.android.gms.maps.GoogleMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: MapUpdater.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lwp3/r0;", "g", "()Lwp3/r0;"}, m122961k = 3, m122962mv = {1, 9, 0})
@SourceDebugExtension
/* renamed from: wp3.w0 */
/* loaded from: classes10.dex */
public final class C80221w0 extends Lambda implements Function0<C80206r0> {

    /* renamed from: d */
    public final /* synthetic */ GoogleMap f331473d;

    /* renamed from: e */
    public final /* synthetic */ C80151b f331474e;

    /* renamed from: f */
    public final /* synthetic */ String f331475f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC42755d f331476g;

    /* renamed from: h */
    public final /* synthetic */ EnumC42771t f331477h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80221w0(GoogleMap googleMap, C80151b c80151b, String str, InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t) {
        super(0);
        this.f331473d = googleMap;
        this.f331474e = c80151b;
        this.f331475f = str;
        this.f331476g = interfaceC42755d;
        this.f331477h = enumC42771t;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C80206r0 invoke() {
        return new C80206r0(this.f331473d, this.f331474e, this.f331475f, this.f331476g, this.f331477h);
    }
}
