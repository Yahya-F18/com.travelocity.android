package kz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ArkoseEventsImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0001\u0018\u00002\u00020\u0001B\u0097\u0002\u0012'\b\u0002\u0010\b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012'\b\u0002\u0010\t\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012'\b\u0002\u0010\n\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012'\b\u0002\u0010\u000b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0015J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0016J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0016J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0016J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0015J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u0015J\u0019\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u0015J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0016J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0016R3\u0010\b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R3\u0010\t\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R3\u0010\n\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R3\u0010\u000b\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001d¨\u0006#"}, m122960d2 = {"Lkz1/b;", "Lkz1/a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ReqResponseLog.KEY_RESPONSE, "", "onCompleted", "onError", "onResize", "onFailed", "Lkotlin/Function0;", "onReady", "onReset", "onHide", "onShow", "onShown", "setInvisible", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "(Ljava/lang/String;)V", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kz1.b */
/* loaded from: classes18.dex */
public final class C42531b implements InterfaceC42530a {

    /* renamed from: a, reason: from kotlin metadata */
    public final Function1<String, Unit> onCompleted;

    /* renamed from: b, reason: from kotlin metadata */
    public final Function1<String, Unit> onError;

    /* renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> onResize;

    /* renamed from: d, reason: from kotlin metadata */
    public final Function1<String, Unit> onFailed;

    /* renamed from: e, reason: from kotlin metadata */
    public final Function0<Unit> onReady;

    /* renamed from: f, reason: from kotlin metadata */
    public final Function0<Unit> onReset;

    /* renamed from: g, reason: from kotlin metadata */
    public final Function0<Unit> onHide;

    /* renamed from: h, reason: from kotlin metadata */
    public final Function0<Unit> onShow;

    /* renamed from: i, reason: from kotlin metadata */
    public final Function0<Unit> onShown;

    /* renamed from: j, reason: from kotlin metadata */
    public final Function0<Unit> setInvisible;

    public C42531b() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    @Override // kz1.InterfaceC42530a
    public void onCompleted(String response) {
        Function1<String, Unit> function1 = this.onCompleted;
        if (function1 != null) {
            function1.invoke(response);
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onError(String response) {
        Function1<String, Unit> function1 = this.onError;
        if (function1 != null) {
            function1.invoke(response);
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onFailed(String response) {
        Function1<String, Unit> function1 = this.onFailed;
        if (function1 != null) {
            function1.invoke(response);
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onHide() {
        Function0<Unit> function0 = this.onHide;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onReady() {
        Function0<Unit> function0 = this.onReady;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onReset() {
        Function0<Unit> function0 = this.onReset;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onResize(String response) {
        Function1<String, Unit> function1 = this.onResize;
        if (function1 != null) {
            function1.invoke(response);
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onShow() {
        Function0<Unit> function0 = this.onShow;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kz1.InterfaceC42530a
    public void onShown() {
        Function0<Unit> function0 = this.onShown;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // kz1.InterfaceC42530a
    public void setInvisible() {
        Function0<Unit> function0 = this.setInvisible;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C42531b(Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06) {
        this.onCompleted = function1;
        this.onError = function12;
        this.onResize = function13;
        this.onFailed = function14;
        this.onReady = function0;
        this.onReset = function02;
        this.onHide = function03;
        this.onShow = function04;
        this.onShown = function05;
        this.setInvisible = function06;
    }

    public /* synthetic */ C42531b(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function1, (i14 & 2) != 0 ? null : function12, (i14 & 4) != 0 ? null : function13, (i14 & 8) != 0 ? null : function14, (i14 & 16) != 0 ? null : function0, (i14 & 32) != 0 ? null : function02, (i14 & 64) != 0 ? null : function03, (i14 & 128) != 0 ? null : function04, (i14 & 256) != 0 ? null : function05, (i14 & 512) != 0 ? null : function06);
    }
}
