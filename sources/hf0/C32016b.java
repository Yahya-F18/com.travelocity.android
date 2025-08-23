package hf0;

import af0.C0755b;
import bf0.InterfaceC6449b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import lf0.C43740i;
import org.jetbrains.annotations.NotNull;

/* compiled from: SdkReference.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lhf0/b;", "", "", "sdkInstanceName", "Lkotlin/Function1;", "Lbf0/b;", "", "onSdkInstanceCaptured", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbf0/b;", "b", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "reference", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: hf0.b */
/* loaded from: classes17.dex */
public final class C32016b {

    /* renamed from: a, reason: from kotlin metadata */
    public final String sdkInstanceName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC6449b, Unit> onSdkInstanceCaptured;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<InterfaceC6449b> reference;

    /* compiled from: SdkReference.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lbf0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: hf0.b$a */
    public static final class a extends Lambda implements Function1<InterfaceC6449b, Unit> {

        /* renamed from: d */
        public static final a f120308d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m94803a(@NotNull InterfaceC6449b it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6449b interfaceC6449b) {
            m94803a(interfaceC6449b);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public C32016b(String str, @NotNull Function1<? super InterfaceC6449b, Unit> onSdkInstanceCaptured) {
        Intrinsics.checkNotNullParameter(onSdkInstanceCaptured, "onSdkInstanceCaptured");
        this.sdkInstanceName = str;
        this.onSdkInstanceCaptured = onSdkInstanceCaptured;
        this.reference = new AtomicReference<>(null);
    }

    /* renamed from: a */
    public final InterfaceC6449b m94801a() {
        InterfaceC6449b interfaceC6449b = this.reference.get();
        if (interfaceC6449b == null) {
            return m94802b();
        }
        C43740i c43740i = interfaceC6449b instanceof C43740i ? (C43740i) interfaceC6449b : null;
        Boolean boolValueOf = c43740i != null ? Boolean.valueOf(c43740i.m137413I()) : null;
        if (boolValueOf == null || boolValueOf.booleanValue()) {
            return interfaceC6449b;
        }
        C76896e1.m240924a(this.reference, interfaceC6449b, null);
        return null;
    }

    /* renamed from: b */
    public final InterfaceC6449b m94802b() {
        InterfaceC6449b interfaceC6449bM2487a;
        synchronized (this.reference) {
            interfaceC6449bM2487a = this.reference.get();
            if (interfaceC6449bM2487a == null) {
                if (C0755b.m2492f(this.sdkInstanceName)) {
                    interfaceC6449bM2487a = C0755b.m2487a(this.sdkInstanceName);
                    this.reference.set(interfaceC6449bM2487a);
                    this.onSdkInstanceCaptured.invoke(interfaceC6449bM2487a);
                } else {
                    interfaceC6449bM2487a = null;
                }
            }
        }
        return interfaceC6449bM2487a;
    }

    public /* synthetic */ C32016b(String str, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? a.f120308d : function1);
    }
}
