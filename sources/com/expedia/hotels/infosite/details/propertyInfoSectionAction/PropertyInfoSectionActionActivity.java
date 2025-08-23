package com.expedia.hotels.infosite.details.propertyInfoSectionAction;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.util.Linkify;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.databinding.ActivityPropertyInfoSectionActionDialogBinding;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.data.hotels.PropertyInfoSectionAction;
import com.expedia.bookings.data.hotels.PropertyInfoSectionActionContent;
import com.expedia.bookings.data.hotels.PropertyInfoSectionActionContentLink;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyInfoSectionActionActivity.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/propertyInfoSectionAction/PropertyInfoSectionActionActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "<init>", "()V", "binding", "Lcom/expedia/bookings/androidcommon/databinding/ActivityPropertyInfoSectionActionDialogBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PropertyInfoSectionActionActivity extends UDSFullScreenDialogActivity {

    @NotNull
    public static final String ACTION_CONTENT_KEY = "ACTION_CONTENT_KEY";

    @NotNull
    public static final String ACTION_TITLE_KEY = "ACTION_TITLE_KEY";
    private ActivityPropertyInfoSectionActionDialogBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PropertyInfoSectionActionActivity.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/propertyInfoSectionAction/PropertyInfoSectionActionActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "action", "Lcom/expedia/bookings/data/hotels/PropertyInfoSectionAction;", PropertyInfoSectionActionActivity.ACTION_TITLE_KEY, "", PropertyInfoSectionActionActivity.ACTION_CONTENT_KEY, "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, PropertyInfoSectionAction action) {
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundle = new Bundle();
            Intent intent = new Intent(context, (Class<?>) PropertyInfoSectionActionActivity.class);
            intent.putExtras(bundle);
            intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
            intent.putExtra(PropertyInfoSectionActionActivity.ACTION_TITLE_KEY, action != null ? action.getToolbarTitle() : null);
            List<PropertyInfoSectionActionContent> contents = action != null ? action.getContents() : null;
            Intrinsics.m123813h(contents, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra(PropertyInfoSectionActionActivity.ACTION_CONTENT_KEY, (Serializable) contents);
            return intent;
        }

        private Companion() {
        }
    }

    private final void initUI() {
        Object serializableExtra;
        String stringExtra = getIntent().getStringExtra(ACTION_TITLE_KEY);
        if (stringExtra != null) {
            setToolbarTitle(stringExtra);
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(ACTION_CONTENT_KEY, ArrayList.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra(ACTION_CONTENT_KEY);
            if (!(serializableExtra2 instanceof ArrayList)) {
                serializableExtra2 = null;
            }
            serializableExtra = (ArrayList) serializableExtra2;
        }
        ArrayList<PropertyInfoSectionActionContent> arrayList = (ArrayList) serializableExtra;
        ArrayList<PropertyInfoSectionActionContentLink> arrayList2 = new ArrayList();
        String str = "";
        if (arrayList != null) {
            for (PropertyInfoSectionActionContent propertyInfoSectionActionContent : arrayList) {
                PropertyInfoSectionActionContentLink link = propertyInfoSectionActionContent.getLink();
                if (link != null) {
                    arrayList2.add(new PropertyInfoSectionActionContentLink(link.getText(), link.getUrl()));
                }
                str = ((Object) str) + propertyInfoSectionActionContent.getText();
                String style = propertyInfoSectionActionContent.getStyle();
                if (style != null && style.length() != 0) {
                    str = ((Object) str) + System.lineSeparator() + System.lineSeparator();
                }
            }
        }
        ActivityPropertyInfoSectionActionDialogBinding activityPropertyInfoSectionActionDialogBinding = this.binding;
        if (activityPropertyInfoSectionActionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            activityPropertyInfoSectionActionDialogBinding = null;
        }
        activityPropertyInfoSectionActionDialogBinding.propertyInfoSectionActionDialogContent.setText(str);
        for (PropertyInfoSectionActionContentLink propertyInfoSectionActionContentLink : arrayList2) {
            Pattern patternCompile = Pattern.compile(propertyInfoSectionActionContentLink.getText());
            Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
            ActivityPropertyInfoSectionActionDialogBinding activityPropertyInfoSectionActionDialogBinding2 = this.binding;
            if (activityPropertyInfoSectionActionDialogBinding2 == null) {
                Intrinsics.m123828w("binding");
                activityPropertyInfoSectionActionDialogBinding2 = null;
            }
            Linkify.addLinks(activityPropertyInfoSectionActionDialogBinding2.propertyInfoSectionActionDialogContent, patternCompile, propertyInfoSectionActionContentLink.getUrl());
        }
    }

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPropertyInfoSectionActionDialogBinding activityPropertyInfoSectionActionDialogBindingInflate = ActivityPropertyInfoSectionActionDialogBinding.inflate(getLayoutInflater());
        this.binding = activityPropertyInfoSectionActionDialogBindingInflate;
        if (activityPropertyInfoSectionActionDialogBindingInflate == null) {
            Intrinsics.m123828w("binding");
            activityPropertyInfoSectionActionDialogBindingInflate = null;
        }
        ConstraintLayout root = activityPropertyInfoSectionActionDialogBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        initUI();
    }
}
