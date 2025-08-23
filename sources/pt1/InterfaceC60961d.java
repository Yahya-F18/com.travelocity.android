package pt1;

import au1.InterfaceC5413a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kt1.C41793d;
import org.jetbrains.annotations.NotNull;

/* compiled from: FieldValidationHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00022\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lpt1/d;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "b", "", "errorMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Z", TextNodeElement.JSON_PROPERTY_TEXT, PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function0;", "isEmpty", "d", "(Lkotlin/jvm/functions/Function0;)Z", "", "Lau1/a;", "e", "()Ljava/util/List;", "validations", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt1.d */
/* loaded from: classes18.dex */
public interface InterfaceC60961d {

    /* compiled from: FieldValidationHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt1.d$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m190401a(@NotNull InterfaceC60961d interfaceC60961d, @NotNull String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return errorMessage.length() == 0;
        }

        /* renamed from: b */
        public static boolean m190402b(@NotNull InterfaceC60961d interfaceC60961d) {
            return !interfaceC60961d.mo190399e().isEmpty();
        }

        /* renamed from: c */
        public static boolean m190403c(@NotNull InterfaceC60961d interfaceC60961d) {
            return C41793d.m131621f(interfaceC60961d.mo190399e());
        }

        /* renamed from: d */
        public static boolean m190404d(@NotNull InterfaceC60961d interfaceC60961d, @NotNull Function0<Boolean> isEmpty) {
            Intrinsics.checkNotNullParameter(isEmpty, "isEmpty");
            if (interfaceC60961d.mo190396b()) {
                return true;
            }
            return !isEmpty.invoke().booleanValue() && interfaceC60961d.mo190395a();
        }
    }

    /* renamed from: a */
    boolean mo190395a();

    /* renamed from: b */
    boolean mo190396b();

    /* renamed from: c */
    boolean mo190397c(@NotNull String errorMessage);

    /* renamed from: d */
    boolean mo190398d(@NotNull Function0<Boolean> isEmpty);

    @NotNull
    /* renamed from: e */
    List<InterfaceC5413a> mo190399e();

    /* renamed from: f */
    String mo190400f(@NotNull String text);
}
