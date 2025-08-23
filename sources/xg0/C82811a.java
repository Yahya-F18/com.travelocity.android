package xg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fs3.InterfaceC27987b;
import java.math.BigInteger;
import kg0.C40417a;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.C41404j;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeterministicTraceSampler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, m122960d2 = {"Lxg0/a;", "Lkg0/a;", "Lfs3/b;", "Lkotlin/Function0;", "", "sampleRateProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "sampleRate", "(F)V", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xg0.a */
/* loaded from: classes17.dex */
public class C82811a extends C40417a<InterfaceC27987b> {

    /* compiled from: DeterministicTraceSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lfs3/b;", "it", "Lkotlin/ULong;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfs3/b;)J"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: xg0.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC27987b, ULong> {

        /* renamed from: d */
        public static final a f341581d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final long m261397a(@NotNull InterfaceC27987b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String strMo33972a = it.mo83370e().mo33972a();
            Intrinsics.checkNotNullExpressionValue(strMo33972a, "it.context().toTraceId()");
            BigInteger bigIntegerM130394k = C41404j.m130394k(strMo33972a);
            if (bigIntegerM130394k != null) {
                return ULong.m123039b(bigIntegerM130394k.longValue());
            }
            return 0L;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ULong invoke(InterfaceC27987b interfaceC27987b) {
            return ULong.m123038a(m261397a(interfaceC27987b));
        }
    }

    /* compiled from: DeterministicTraceSampler.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xg0.a$b */
    public static final class b extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ float f341582d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14) {
            super(0);
            this.f341582d = f14;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.f341582d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C82811a(@NotNull Function0<Float> sampleRateProvider) {
        super(a.f341581d, sampleRateProvider);
        Intrinsics.checkNotNullParameter(sampleRateProvider, "sampleRateProvider");
    }

    public C82811a(float f14) {
        this(new b(f14));
    }
}
