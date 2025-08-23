package v13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v13.AbstractC77121m;
import x03.EnumC81292f2;

/* compiled from: PageStateModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000fR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0015\u0010\u000fR+\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u000b0\u001a8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0011\u0010\u001dR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b!\u0010\u000f¨\u0006#"}, m122960d2 = {"Lv13/l;", "", "Lv13/m;", "state", "<init>", "(Lv13/m;)V", "newState", "", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Ln0/i1;", "", "Ln0/i1;", "e", "()Ln0/i1;", "isGenericError", "b", "h", "isSuccess", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "isLoadingVisible", "d", "readOnly", "", "Lv13/n;", "Ljava/util/Map;", "()Ljava/util/Map;", "errorData", "Lx03/f2;", "socialLoadingProvider", "g", "isPartialError", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v13.l */
/* loaded from: classes3.dex */
public final class C77120l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isGenericError;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isSuccess;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> isLoadingVisible;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> readOnly;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC53449i1<PartialErrorData>> errorData;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC81292f2> socialLoadingProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isPartialError;

    public C77120l(@NotNull AbstractC77121m state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Boolean bool = Boolean.FALSE;
        this.isGenericError = C53513x2.m167685f(bool, null, 2, null);
        this.isSuccess = C53513x2.m167685f(bool, null, 2, null);
        this.isLoadingVisible = C53513x2.m167685f(null, null, 2, null);
        this.readOnly = C53513x2.m167685f(bool, null, 2, null);
        this.errorData = new LinkedHashMap();
        this.socialLoadingProvider = C53513x2.m167685f(null, null, 2, null);
        this.isPartialError = C53513x2.m167685f(bool, null, 2, null);
        m241897i(state);
    }

    /* renamed from: a */
    public final void m241889a() {
        Iterator<Map.Entry<String, InterfaceC53449i1<PartialErrorData>>> it = this.errorData.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().setValue(null);
        }
    }

    @NotNull
    /* renamed from: b */
    public final Map<String, InterfaceC53449i1<PartialErrorData>> m241890b() {
        return this.errorData;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<Boolean> m241891c() {
        return this.readOnly;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC53449i1<EnumC81292f2> m241892d() {
        return this.socialLoadingProvider;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<Boolean> m241893e() {
        return this.isGenericError;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC53449i1<String> m241894f() {
        return this.isLoadingVisible;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC53449i1<Boolean> m241895g() {
        return this.isPartialError;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC53449i1<Boolean> m241896h() {
        return this.isSuccess;
    }

    /* renamed from: i */
    public final void m241897i(@NotNull AbstractC77121m newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState instanceof AbstractC77121m.Loading) {
            this.isLoadingVisible.setValue(((AbstractC77121m.Loading) newState).getButtonId());
            m241889a();
            this.readOnly.setValue(Boolean.TRUE);
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.isSuccess;
            Boolean bool = Boolean.FALSE;
            interfaceC53449i1.setValue(bool);
            this.isGenericError.setValue(bool);
            this.isPartialError.setValue(bool);
            return;
        }
        if (newState instanceof AbstractC77121m.a) {
            this.isLoadingVisible.setValue(null);
            m241889a();
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.readOnly;
            Boolean bool2 = Boolean.FALSE;
            interfaceC53449i12.setValue(bool2);
            this.isSuccess.setValue(bool2);
            this.isGenericError.setValue(bool2);
            this.isPartialError.setValue(bool2);
            this.socialLoadingProvider.setValue(null);
            return;
        }
        if (newState instanceof AbstractC77121m.f) {
            this.isLoadingVisible.setValue(null);
            m241889a();
            InterfaceC53449i1<Boolean> interfaceC53449i13 = this.readOnly;
            Boolean bool3 = Boolean.TRUE;
            interfaceC53449i13.setValue(bool3);
            this.isSuccess.setValue(bool3);
            InterfaceC53449i1<Boolean> interfaceC53449i14 = this.isGenericError;
            Boolean bool4 = Boolean.FALSE;
            interfaceC53449i14.setValue(bool4);
            this.isPartialError.setValue(bool4);
            return;
        }
        if (newState instanceof AbstractC77121m.PartialError) {
            this.isLoadingVisible.setValue(null);
            AbstractC77121m.PartialError partialError = (AbstractC77121m.PartialError) newState;
            InterfaceC53449i1<PartialErrorData> interfaceC53449i15 = this.errorData.get(partialError.getErrorData().getElementId());
            if (interfaceC53449i15 != null) {
                interfaceC53449i15.setValue(partialError.getErrorData());
            }
            InterfaceC53449i1<Boolean> interfaceC53449i16 = this.readOnly;
            Boolean bool5 = Boolean.FALSE;
            interfaceC53449i16.setValue(bool5);
            this.isSuccess.setValue(bool5);
            this.isGenericError.setValue(bool5);
            this.isPartialError.setValue(Boolean.TRUE);
            this.socialLoadingProvider.setValue(null);
            return;
        }
        if (newState instanceof AbstractC77121m.b) {
            this.isLoadingVisible.setValue(null);
            m241889a();
            InterfaceC53449i1<Boolean> interfaceC53449i17 = this.readOnly;
            Boolean bool6 = Boolean.TRUE;
            interfaceC53449i17.setValue(bool6);
            InterfaceC53449i1<Boolean> interfaceC53449i18 = this.isSuccess;
            Boolean bool7 = Boolean.FALSE;
            interfaceC53449i18.setValue(bool7);
            this.isGenericError.setValue(bool6);
            this.isPartialError.setValue(bool7);
            this.socialLoadingProvider.setValue(null);
            return;
        }
        if (newState instanceof AbstractC77121m.SocialLoading) {
            this.isLoadingVisible.setValue(null);
            m241889a();
            this.readOnly.setValue(Boolean.TRUE);
            InterfaceC53449i1<Boolean> interfaceC53449i19 = this.isSuccess;
            Boolean bool8 = Boolean.FALSE;
            interfaceC53449i19.setValue(bool8);
            this.isGenericError.setValue(bool8);
            this.isPartialError.setValue(bool8);
            this.socialLoadingProvider.setValue(((AbstractC77121m.SocialLoading) newState).getProvider());
        }
    }
}
