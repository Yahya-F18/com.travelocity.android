package com.expedia.bookings.androidcommon.socialshare;

import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import md0.UserSelectedFiltersInput;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: GrowthShareViewModel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001c\u0010%\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001e\u0010(\u001a\u0004\u0018\u00010\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\u001e\u0010+\u001a\u0004\u0018\u00010\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001e\u00105\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0004068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u00108R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0004068&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u00108R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020@068&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u00108R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u00108R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020@068&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u00108R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020@068&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u00108R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020@068&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u00108R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001a068&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u00108R\u001e\u0010O\u001a\u0004\u0018\u00010\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u0010\u001c\"\u0004\bN\u0010\u001eR\u001e\u0010R\u001a\u0004\u0018\u00010\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010\u001c\"\u0004\bQ\u0010\u001eR\u0016\u0010U\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "", "", "value", "", "setValueToShowShareSheet", "(Z)V", "cleanUp", "()V", "setupSubscribe", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "screenState", "updateScreenState", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;)V", "", "Lmd0/uz4;", "getFilters", "()Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "getScreenshotUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "screenshotUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "getShareUtil", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "", "getImageUrlPath", "()Ljava/lang/String;", "setImageUrlPath", "(Ljava/lang/String;)V", "imageUrlPath", "getShareTitle", "setShareTitle", "shareTitle", "getShareMessage", "setShareMessage", "shareMessage", "getUrlParams", "setUrlParams", "urlParams", "getMcicidParams", "setMcicidParams", "mcicidParams", "", "getDeepLinkParams", "()Ljava/util/Map;", "deepLinkParams", "Ljava/io/File;", "getScreenshotFile", "()Ljava/io/File;", "setScreenshotFile", "(Ljava/io/File;)V", "screenshotFile", "Lvt3/b;", "getShareButtonClickedObservable", "()Lvt3/b;", "shareButtonClickedObservable", "getShowErrorDialogObservable", "showErrorDialogObservable", "getShowProgressDialogObservable", "showProgressDialogObservable", "getTakeScreenshotObservable", "takeScreenshotObservable", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "getShareParamsObservable", "shareParamsObservable", "getShowShareSheet", "showShareSheet", "getShowScreenshotDialogObservable", "showScreenshotDialogObservable", "getScreenshotShareClicked", "screenshotShareClicked", "getNotNowClicked", "notNowClicked", "getShareButtonDescriptionObservable", "shareButtonDescriptionObservable", "getPropertyId", "setPropertyId", "propertyId", "getEvaluatedBucketId", "setEvaluatedBucketId", "evaluatedBucketId", "getSaveOnShareEnabled", "()Ljava/lang/Boolean;", "saveOnShareEnabled", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GrowthShareViewModel {
    void cleanUp();

    @NotNull
    Map<String, String> getDeepLinkParams();

    String getEvaluatedBucketId();

    @NotNull
    List<UserSelectedFiltersInput> getFilters();

    String getImageUrlPath();

    String getMcicidParams();

    @NotNull
    C78332b<ShareParams> getNotNowClicked();

    String getPropertyId();

    Boolean getSaveOnShareEnabled();

    File getScreenshotFile();

    @NotNull
    C78332b<ShareParams> getScreenshotShareClicked();

    @NotNull
    IScreenshotUtil getScreenshotUtil();

    @NotNull
    C78332b<Unit> getShareButtonClickedObservable();

    @NotNull
    C78332b<String> getShareButtonDescriptionObservable();

    @NotNull
    String getShareMessage();

    @NotNull
    C78332b<ShareParams> getShareParamsObservable();

    @NotNull
    String getShareTitle();

    @NotNull
    IShareUtils getShareUtil();

    @NotNull
    C78332b<Boolean> getShowErrorDialogObservable();

    @NotNull
    C78332b<Boolean> getShowProgressDialogObservable();

    @NotNull
    C78332b<ShareParams> getShowScreenshotDialogObservable();

    @NotNull
    C78332b<Boolean> getShowShareSheet();

    @NotNull
    C78332b<Unit> getTakeScreenshotObservable();

    String getUrlParams();

    void setEvaluatedBucketId(String str);

    void setImageUrlPath(String str);

    void setMcicidParams(String str);

    void setPropertyId(String str);

    void setScreenshotFile(File file);

    void setShareMessage(@NotNull String str);

    void setShareTitle(@NotNull String str);

    void setUrlParams(String str);

    void setValueToShowShareSheet(boolean value);

    void setupSubscribe();

    void updateScreenState(@NotNull ShareScreenState screenState);
}
