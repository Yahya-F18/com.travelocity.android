package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ltv2/b0;", "Ltv2/l0;", "Lkotlin/Function0;", "", "payload", "<init>", "(Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function0;", "Ltv2/r0;", "b", "Ltv2/r0;", "d", "()Ltv2/r0;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.b0 */
/* loaded from: classes2.dex */
public final class C74229b0 extends AbstractC74249l0<Function0<? extends Unit>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC74261r0 topic;

    /* JADX WARN: Multi-variable type inference failed */
    public C74229b0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static final Unit m233942b() {
        return Unit.f159932a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Function0<Unit> getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: d, reason: from getter */
    public EnumC74261r0 getTopic() {
        return this.topic;
    }

    public /* synthetic */ C74229b0(Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function0() { // from class: tv2.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C74229b0.m233942b();
            }
        } : function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74229b0(@NotNull Function0<Unit> payload) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = EnumC74261r0.f300086l;
    }
}
