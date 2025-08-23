package p723x0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import kotlin.InterfaceC53425d2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81230h;

/* compiled from: RememberSaveable.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003BG\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0013\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00002\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J!\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0016\u0010\u000b\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 R \u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lx0/d;", "T", "Lx0/m;", "Ln0/d2;", "Lx0/k;", "", "saver", "Lx0/h;", "registry", "", Element.JSON_PROPERTY_KEY, "value", "", "inputs", "<init>", "(Lx0/k;Lx0/h;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V", "", "h", "()V", "i", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "b", PhoneLaunchActivity.TAG, "e", "g", "([Ljava/lang/Object;)Ljava/lang/Object;", "d", "Lx0/k;", "Lx0/h;", "Ljava/lang/String;", "Ljava/lang/Object;", "[Ljava/lang/Object;", "Lx0/h$a;", "Lx0/h$a;", "entry", "Lkotlin/Function0;", "j", "Lkotlin/jvm/functions/Function0;", "valueProvider", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x0.d */
/* loaded from: classes.dex */
public final class C81226d<T> implements InterfaceC81235m, InterfaceC53425d2 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC81233k<T, Object> saver;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC81230h registry;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String key;

    /* renamed from: g, reason: from kotlin metadata */
    public T value;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public Object[] inputs;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC81230h.a entry;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<Object> valueProvider = new a(this);

    /* compiled from: RememberSaveable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x0.d$a */
    public static final class a extends Lambda implements Function0<Object> {

        /* renamed from: d */
        public final /* synthetic */ C81226d<T> f335391d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C81226d<T> c81226d) {
            super(0);
            this.f335391d = c81226d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterfaceC81233k interfaceC81233k = this.f335391d.saver;
            C81226d<T> c81226d = this.f335391d;
            Object obj = c81226d.value;
            if (obj != null) {
                return interfaceC81233k.save(c81226d, obj);
            }
            throw new IllegalArgumentException("Value should be initialized");
        }
    }

    public C81226d(@NotNull InterfaceC81233k<T, Object> interfaceC81233k, InterfaceC81230h interfaceC81230h, @NotNull String str, T t14, @NotNull Object[] objArr) {
        this.saver = interfaceC81233k;
        this.registry = interfaceC81230h;
        this.key = str;
        this.value = t14;
        this.inputs = objArr;
    }

    /* renamed from: h */
    private final void m256802h() {
        InterfaceC81230h interfaceC81230h = this.registry;
        if (this.entry == null) {
            if (interfaceC81230h != null) {
                C81225c.m256797f(interfaceC81230h, this.valueProvider.invoke());
                this.entry = interfaceC81230h.mo8095b(this.key, this.valueProvider);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.entry + ") is not null").toString());
    }

    @Override // p723x0.InterfaceC81235m
    /* renamed from: a */
    public boolean mo256803a(@NotNull Object value) {
        InterfaceC81230h interfaceC81230h = this.registry;
        return interfaceC81230h == null || interfaceC81230h.mo8094a(value);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        m256802h();
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
        InterfaceC81230h.a aVar = this.entry;
        if (aVar != null) {
            aVar.mo256822a();
        }
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        InterfaceC81230h.a aVar = this.entry;
        if (aVar != null) {
            aVar.mo256822a();
        }
    }

    /* renamed from: g */
    public final T m256804g(@NotNull Object[] inputs) {
        if (Arrays.equals(inputs, this.inputs)) {
            return this.value;
        }
        return null;
    }

    /* renamed from: i */
    public final void m256805i(@NotNull InterfaceC81233k<T, Object> saver, InterfaceC81230h registry, @NotNull String key, T value, @NotNull Object[] inputs) {
        boolean z14;
        boolean z15 = true;
        if (this.registry != registry) {
            this.registry = registry;
            z14 = true;
        } else {
            z14 = false;
        }
        if (Intrinsics.m123810e(this.key, key)) {
            z15 = z14;
        } else {
            this.key = key;
        }
        this.saver = saver;
        this.value = value;
        this.inputs = inputs;
        InterfaceC81230h.a aVar = this.entry;
        if (aVar == null || !z15) {
            return;
        }
        if (aVar != null) {
            aVar.mo256822a();
        }
        this.entry = null;
        m256802h();
    }
}
