package com.expedia.bookings.androidcommon.cleanlinessPractices;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.databinding.ActivityCleanlinessAndSafetyPracticesBinding;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.CleanlinessAndSafetyPractices;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyActivity.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\rH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "<init>", "()V", "activityVM", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;", "getActivityVM", "()Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;", "setActivityVM", "(Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;)V", "binding", "Lcom/expedia/bookings/androidcommon/databinding/ActivityCleanlinessAndSafetyPracticesBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getDataFromIntent", "initUI", "setUpRecyclerView", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyActivity extends UDSFullScreenDialogActivity {
    public CleanlinessAndSafetyActivityVM activityVM;
    private ActivityCleanlinessAndSafetyPracticesBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CleanlinessAndSafetyActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "cleanlinessAndSafetyPractices", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cleanlinessAndSafetyPractices, "cleanlinessAndSafetyPractices");
            Intent intent = new Intent(context, (Class<?>) CleanlinessAndSafetyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable(Codes.CLEANLINESS_AND_SAFETY_MEASURES, cleanlinessAndSafetyPractices);
            intent.putExtras(bundle);
            intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
            return intent;
        }

        private Companion() {
        }
    }

    private final void getDataFromIntent() {
        Object serializableExtra;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(Codes.CLEANLINESS_AND_SAFETY_MEASURES, CleanlinessAndSafetyPractices.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra(Codes.CLEANLINESS_AND_SAFETY_MEASURES);
            if (!(serializableExtra2 instanceof CleanlinessAndSafetyPractices)) {
                serializableExtra2 = null;
            }
            serializableExtra = (CleanlinessAndSafetyPractices) serializableExtra2;
        }
        getActivityVM().setCleanlinessAndSafetyData((CleanlinessAndSafetyPractices) serializableExtra);
    }

    private final void initUI() {
        setToolbarTitle(getActivityVM().getToolbarTitle());
        setUpRecyclerView();
    }

    private final void setUpRecyclerView() {
        ActivityCleanlinessAndSafetyPracticesBinding activityCleanlinessAndSafetyPracticesBinding = this.binding;
        if (activityCleanlinessAndSafetyPracticesBinding == null) {
            Intrinsics.m123828w("binding");
            activityCleanlinessAndSafetyPracticesBinding = null;
        }
        RecyclerView recyclerView = activityCleanlinessAndSafetyPracticesBinding.cleanlinessActivityRV;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(getActivityVM().getAdapter());
    }

    @NotNull
    public final CleanlinessAndSafetyActivityVM getActivityVM() {
        CleanlinessAndSafetyActivityVM cleanlinessAndSafetyActivityVM = this.activityVM;
        if (cleanlinessAndSafetyActivityVM != null) {
            return cleanlinessAndSafetyActivityVM;
        }
        Intrinsics.m123828w("activityVM");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCleanlinessAndSafetyPracticesBinding activityCleanlinessAndSafetyPracticesBindingInflate = ActivityCleanlinessAndSafetyPracticesBinding.inflate(getLayoutInflater());
        this.binding = activityCleanlinessAndSafetyPracticesBindingInflate;
        if (activityCleanlinessAndSafetyPracticesBindingInflate == null) {
            Intrinsics.m123828w("binding");
            activityCleanlinessAndSafetyPracticesBindingInflate = null;
        }
        RecyclerView root = activityCleanlinessAndSafetyPracticesBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        getDataFromIntent();
        initUI();
    }

    public final void setActivityVM(@NotNull CleanlinessAndSafetyActivityVM cleanlinessAndSafetyActivityVM) {
        Intrinsics.checkNotNullParameter(cleanlinessAndSafetyActivityVM, "<set-?>");
        this.activityVM = cleanlinessAndSafetyActivityVM;
    }
}
