package com.expedia.bookings.shaketoreport.view;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.shaketoreport.service.ShakeToReportService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import vx3.C78546a;
import zs3.InterfaceC88517g;

/* compiled from: ShakeToReportViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001DB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\"\u0010\u001c\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0016R$\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u0016RB\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001d\"\u0004\b+\u0010\u0016RB\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*RB\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(\"\u0004\b1\u0010*R$\u0010\u0018\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u001d\"\u0004\b2\u0010\u0016R\u0016\u00103\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001d\"\u0004\b7\u0010\u0016R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u0002090<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b0<8\u0006¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@¨\u0006E"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewData;", "viewData", "Lcom/expedia/bookings/shaketoreport/service/ShakeToReportService;", "service", "<init>", "(Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewData;Lcom/expedia/bookings/shaketoreport/service/ShakeToReportService;)V", "", "goBackToFormWithError", "()V", "Lcom/expedia/bookings/shaketoreport/view/ShakeToReportUIState;", "getState", "()Lcom/expedia/bookings/shaketoreport/view/ShakeToReportUIState;", "", "email", "", "validExpediaEmail", "(Ljava/lang/String;)Z", "updateState", "topic", "updateTopic", "(Ljava/lang/String;)V", "updateEmail", "description", "updateDescription", "submit", "Lcom/expedia/bookings/shaketoreport/service/ShakeToReportService;", "screenName", "Ljava/lang/String;", "getScreenName", "()Ljava/lang/String;", "setScreenName", "value", "apiError", "setApiError", "Lkotlin/Pair;", "lob", "Lkotlin/Pair;", "getLob", "()Lkotlin/Pair;", "setLob", "(Lkotlin/Pair;)V", "setTopic", "severity", "getSeverity", "setSeverity", "path", "getPath", "setPath", "setDescription", "topicEdited", "Z", "descriptionEdited", "emailEdited", "setEmail", "Law3/e0;", "Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewModelImpl$ScreenState;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "_formState", "formState", "getFormState", "ScreenState", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShakeToReportViewModelImpl extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<ShakeToReportUIState> _formState;

    @NotNull
    private final InterfaceC5597e0<ScreenState> _uiState;

    @NotNull
    private String apiError;

    @NotNull
    private String description;
    private boolean descriptionEdited;

    @NotNull
    private String email;
    private boolean emailEdited;

    @NotNull
    private final InterfaceC5625s0<ShakeToReportUIState> formState;

    @NotNull
    private Pair<String, String> lob;

    @NotNull
    private Pair<String, String> path;

    @NotNull
    private String screenName;

    @NotNull
    private final ShakeToReportService service;

    @NotNull
    private Pair<String, String> severity;

    @NotNull
    private String topic;
    private boolean topicEdited;

    @NotNull
    private final InterfaceC5625s0<ScreenState> uiState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ShakeToReportViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/view/ShakeToReportViewModelImpl$ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "FORM", "REQUEST_IN_PROGRESS", "AFTER_ANIMATION", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ScreenState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScreenState[] $VALUES;
        public static final ScreenState FORM = new ScreenState("FORM", 0);
        public static final ScreenState REQUEST_IN_PROGRESS = new ScreenState("REQUEST_IN_PROGRESS", 1);
        public static final ScreenState AFTER_ANIMATION = new ScreenState("AFTER_ANIMATION", 2);

        private static final /* synthetic */ ScreenState[] $values() {
            return new ScreenState[]{FORM, REQUEST_IN_PROGRESS, AFTER_ANIMATION};
        }

        static {
            ScreenState[] screenStateArr$values = $values();
            $VALUES = screenStateArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(screenStateArr$values);
        }

        private ScreenState(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<ScreenState> getEntries() {
            return $ENTRIES;
        }

        public static ScreenState valueOf(String str) {
            return (ScreenState) Enum.valueOf(ScreenState.class, str);
        }

        public static ScreenState[] values() {
            return (ScreenState[]) $VALUES.clone();
        }
    }

    public ShakeToReportViewModelImpl(@NotNull ShakeToReportViewData viewData, @NotNull ShakeToReportService service) {
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.screenName = "";
        this.apiError = "";
        this.lob = viewData.defaultLoBOption();
        this.topic = "";
        this.severity = viewData.defaultSeverityOption();
        this.path = viewData.defaultPathOption();
        this.description = "";
        this.email = "";
        InterfaceC5597e0<ScreenState> interfaceC5597e0M25784a = C5629u0.m25784a(ScreenState.FORM);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<ShakeToReportUIState> interfaceC5597e0M25784a2 = C5629u0.m25784a(getState());
        this._formState = interfaceC5597e0M25784a2;
        this.formState = C5608k.m25678b(interfaceC5597e0M25784a2);
    }

    private final ShakeToReportUIState getState() {
        boolean z14;
        String str;
        String str2;
        String str3;
        String str4 = "";
        if (this.topicEdited && this.topic.length() == 0) {
            str = ShakeToReportViewModelImplKt.FIELD_CANNOT_BE_EMPTY;
            z14 = false;
        } else {
            z14 = true;
            str = "";
        }
        if (this.emailEdited) {
            if (this.email.length() == 0) {
                str3 = ShakeToReportViewModelImplKt.EMAIL_EMPTY_ERROR;
            } else {
                if (!validExpediaEmail(this.email)) {
                    str3 = ShakeToReportViewModelImplKt.EMAIL_INVALID_ERROR;
                }
                str2 = "";
            }
            str2 = str3;
            z14 = false;
        } else {
            str2 = "";
        }
        if (this.descriptionEdited && this.description.length() == 0) {
            str4 = ShakeToReportViewModelImplKt.DESCRIPTION_EMPTY_ERROR;
            z14 = false;
        }
        return new ShakeToReportUIState((this.topicEdited && this.emailEdited && this.descriptionEdited) ? z14 : false, this.severity, this.path, this.description, str4, this.topic, str, this.lob, this.email, str2, this.apiError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goBackToFormWithError() {
        setApiError("An error occurred while submitting your report. Please try again.");
        this._uiState.setValue(ScreenState.FORM);
    }

    private final void setApiError(String str) {
        this.apiError = str;
        updateState();
    }

    private final void setDescription(String str) {
        this.description = str;
        updateState();
    }

    private final void setEmail(String str) {
        this.email = str;
        updateState();
    }

    private final void setTopic(String str) {
        this.topic = str;
        updateState();
    }

    private final boolean validExpediaEmail(String email) {
        return C41405k.m130421z(email, ShakeToReportViewModelImplKt.EMAIL_VALIDATION, false, 2, null);
    }

    @NotNull
    public final InterfaceC5625s0<ShakeToReportUIState> getFormState() {
        return this.formState;
    }

    @NotNull
    public final Pair<String, String> getLob() {
        return this.lob;
    }

    @NotNull
    public final Pair<String, String> getPath() {
        return this.path;
    }

    @NotNull
    public final String getScreenName() {
        return this.screenName;
    }

    @NotNull
    public final Pair<String, String> getSeverity() {
        return this.severity;
    }

    @NotNull
    public final InterfaceC5625s0<ScreenState> getUiState() {
        return this.uiState;
    }

    public final void setLob(@NotNull Pair<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.lob = value;
        updateState();
    }

    public final void setPath(@NotNull Pair<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.path = value;
        updateState();
    }

    public final void setScreenName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final void setSeverity(@NotNull Pair<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.severity = value;
        updateState();
    }

    public final void submit() {
        this._uiState.setValue(ScreenState.REQUEST_IN_PROGRESS);
        this.service.report(this.email, this.description, this.screenName, this.topic, this.lob.m122970e(), this.path.m122970e(), this.severity.m122970e()).m255847q(new InterfaceC88517g() { // from class: com.expedia.bookings.shaketoreport.view.ShakeToReportViewModelImpl.submit.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Response<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.isSuccessful()) {
                    ShakeToReportViewModelImpl.this._uiState.setValue(ScreenState.AFTER_ANIMATION);
                } else {
                    ShakeToReportViewModelImpl.this.goBackToFormWithError();
                }
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.shaketoreport.view.ShakeToReportViewModelImpl.submit.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C78546a.INSTANCE.mo246637b(throwable);
                ShakeToReportViewModelImpl.this.goBackToFormWithError();
            }
        });
    }

    public final void updateDescription(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.descriptionEdited = true;
        setDescription(description);
    }

    public final void updateEmail(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.emailEdited = true;
        setEmail(email);
    }

    public final void updateState() {
        this._formState.setValue(getState());
    }

    public final void updateTopic(@NotNull String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topicEdited = true;
        setTopic(topic);
    }
}
