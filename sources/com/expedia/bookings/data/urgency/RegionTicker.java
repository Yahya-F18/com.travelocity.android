package com.expedia.bookings.data.urgency;

/* loaded from: classes4.dex */
public class RegionTicker {
    String displayName;
    RegionLevelData regionLevelData;

    public class CompressionSummary {
        int score;
        String status;

        private CompressionSummary() {
        }
    }

    public class RegionLevelData {
        CompressionSummary compressionSummary;

        private RegionLevelData() {
        }
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getScore() {
        return this.regionLevelData.compressionSummary.score;
    }
}
