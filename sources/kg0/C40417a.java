package kg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeterministicSampler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0010B)\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lkg0/a;", "", "T", "Lkg0/c;", "Lkotlin/Function1;", "Lkotlin/ULong;", "idConverter", "Lkotlin/Function0;", "", "sampleRateProvider", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "item", "", "b", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Float;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: kg0.a */
/* loaded from: classes17.dex */
public class C40417a<T> implements InterfaceC40419c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, ULong> idConverter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> sampleRateProvider;

    /* compiled from: DeterministicSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kg0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ float f157254d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14) {
            super(0);
            this.f157254d = f14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Sample rate value provided " + this.f157254d + " is below 0, setting it to 0.";
        }
    }

    /* compiled from: DeterministicSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kg0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ float f157255d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14) {
            super(0);
            this.f157255d = f14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Sample rate value provided " + this.f157255d + " is above 100, setting it to 100.";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C40417a(@NotNull Function1<? super T, ULong> idConverter, @NotNull Function0<Float> sampleRateProvider) {
        Intrinsics.checkNotNullParameter(idConverter, "idConverter");
        Intrinsics.checkNotNullParameter(sampleRateProvider, "sampleRateProvider");
        this.idConverter = idConverter;
        this.sampleRateProvider = sampleRateProvider;
    }

    @Override // kg0.InterfaceC40419c
    @NotNull
    /* renamed from: a */
    public Float mo121398a() {
        float fFloatValue = this.sampleRateProvider.invoke().floatValue();
        float f14 = 0.0f;
        if (fFloatValue >= 0.0f) {
            f14 = 100.0f;
            if (fFloatValue > 100.0f) {
                InterfaceC6448a.b.m28025a(InterfaceC6448a.INSTANCE.m28024a(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new c(fFloatValue), null, false, null, 56, null);
            }
            return Float.valueOf(fFloatValue);
        }
        InterfaceC6448a.b.m28025a(InterfaceC6448a.INSTANCE.m28024a(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new b(fFloatValue), null, false, null, 56, null);
        fFloatValue = f14;
        return Float.valueOf(fFloatValue);
    }

    @Override // kg0.InterfaceC40419c
    /* renamed from: b */
    public boolean mo121399b(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        float fFloatValue = mo121398a().floatValue();
        if (fFloatValue >= 100.0f) {
            return true;
        }
        return fFloatValue > 0.0f && Long.compareUnsigned(ULong.m123039b(this.idConverter.invoke(item).getData() * 1111111111111111111L), UnsignedKt.m123085a((UnsignedKt.m123088d(-1L) * ((double) fFloatValue)) / ((double) 100.0f))) < 0;
    }
}
