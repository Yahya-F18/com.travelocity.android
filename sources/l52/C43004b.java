package l52;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.InterfaceC24057e1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FareAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ll52/b;", "Le52/h;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Le52/c;", "", "onActionHandle", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "action", "b", "(Le52/c;)V", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "getOnActionHandle", "()Lkotlin/jvm/functions/Function1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l52.b */
/* loaded from: classes19.dex */
public class C43004b extends C24064h {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC24049c, Unit> onActionHandle;

    /* compiled from: FareAction.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"l52/b$a", "Le52/e1;", "Landroid/content/Context;", "context", "", "url", "", "openExternally", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, "", "launchUrl", "(Landroid/content/Context;Ljava/lang/String;ZZ)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l52.b$a */
    public static final class a implements InterfaceC24057e1 {
        @Override // e52.InterfaceC24057e1
        public void launchUrl(Context context, String url, boolean openExternally, boolean openLaunchScreenOnBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C43004b(@NotNull Context context, @NotNull Function1<? super AbstractC24049c, Unit> onActionHandle) {
        super(context, new a(), null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onActionHandle, "onActionHandle");
        this.onActionHandle = onActionHandle;
    }

    @Override // e52.C24064h
    /* renamed from: b */
    public void mo70884b(@NotNull AbstractC24049c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onActionHandle.invoke(action);
    }
}
