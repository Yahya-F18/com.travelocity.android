package com.expedia.bookings.survey;

import android.content.Context;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.qualtrics.digital.Qualtrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QualtricsInitializer.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/survey/QualtricsInitializer;", "", "qualtrics", "Lcom/qualtrics/digital/Qualtrics;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "(Lcom/qualtrics/digital/Qualtrics;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "initForCurrentFlavour", "", "context", "Landroid/content/Context;", "initExpedia", "initHCom", "initVrbo", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class QualtricsInitializer {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final Qualtrics qualtrics;

    public QualtricsInitializer(@NotNull Qualtrics qualtrics, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.qualtrics = qualtrics;
        this.buildConfigProvider = buildConfigProvider;
    }

    private final void initExpedia(Context context) {
        Qualtrics qualtrics = this.qualtrics;
        QualtricsProjectInfo qualtricsProjectInfo = QualtricsProjectInfo.EXPEDIA;
        qualtrics.initializeProject(qualtricsProjectInfo.getBrandId(), qualtricsProjectInfo.getProjectId(), context);
        this.qualtrics.properties.setString(QualtricsProperty.APP_ID.getKey(), qualtricsProjectInfo.getAppId());
    }

    private final void initHCom(Context context) {
        Qualtrics qualtrics = this.qualtrics;
        QualtricsProjectInfo qualtricsProjectInfo = QualtricsProjectInfo.HCOM;
        qualtrics.initializeProject(qualtricsProjectInfo.getBrandId(), qualtricsProjectInfo.getProjectId(), context);
        this.qualtrics.properties.setString(QualtricsProperty.APP_ID.getKey(), qualtricsProjectInfo.getAppId());
    }

    private final void initVrbo(Context context) {
        Qualtrics qualtrics = this.qualtrics;
        QualtricsProjectInfo qualtricsProjectInfo = QualtricsProjectInfo.VRBO;
        qualtrics.initializeProject(qualtricsProjectInfo.getBrandId(), qualtricsProjectInfo.getProjectId(), context);
        this.qualtrics.properties.setString(QualtricsProperty.APP_ID.getKey(), qualtricsProjectInfo.getAppId());
    }

    public final void initForCurrentFlavour(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String flavor = this.buildConfigProvider.getFlavor();
        int iHashCode = flavor.hashCode();
        if (iHashCode == -1309367916) {
            if (flavor.equals("expedia")) {
                initExpedia(context);
            }
        } else if (iHashCode == 3196953) {
            if (flavor.equals("hcom")) {
                initHCom(context);
            }
        } else if (iHashCode == 3628041 && flavor.equals("vrbo")) {
            initVrbo(context);
        }
    }
}
