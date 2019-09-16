package model.collision;

import model.common.Movement;
import model.common.Position;
import model.entities.GameEntity;

public final class CollisionUtils {
    private CollisionUtils() {
    }

    public static boolean collide(final GameEntity firstEntity, final GameEntity secondEntity) {
        final Position pos = firstEntity.getActualPosition();
        final Movement mov = firstEntity.getActualMovement();
        double ax, ay, bx, by, cx, cy, dx, dy;
        final double xFirstOffset = firstEntity.getDimension().getWidth();
        final double yFirstOffset = firstEntity.getDimension().getWidth();
        ax = pos.getX() + mov.getXMovement();
        ay = pos.getY() + mov.getYMovement();
        bx = ax + xFirstOffset;
        by = ay;
        cx = ax;
        cy = ay + yFirstOffset;
        dx = bx;
        dy = cy;

        double ex, ey;
        ex = secondEntity.getActualPosition().getX();
        ey = secondEntity.getActualPosition().getY();
        final double xSecondOffset = secondEntity.getDimension().getWidth();
        final double ySecondOffset = secondEntity.getDimension().getWidth();

        // return (ex > ax && ex < bx) && (ey > ay && ey < cy);
        return (ax > ex && ax < ex + xSecondOffset) && (ay > ey && ay < ey + ySecondOffset)
                || (bx > ex && bx < ex + xSecondOffset) && (by > ey && by < ey + ySecondOffset)
                || (cx > ex && cx < ex + xSecondOffset) && (cy > ey && cy < ey + ySecondOffset)
                || (dx > ex && dx < ex + xSecondOffset) && (dy > ey && dy < ey + ySecondOffset);

    }

    public static boolean collideWithBorder(final GameEntity gameEntity, double xLimit, double yLimit) {
        final Position pos = gameEntity.getActualPosition();
        final Movement mov = gameEntity.getActualMovement();
        final double xFirstOffset = gameEntity.getDimension().getWidth();
        final double yFirstOffset = gameEntity.getDimension().getWidth();
        double ax, ay, bx, cy;
        ax = pos.getX() + mov.getXMovement();
        ay = pos.getY() + mov.getYMovement();
        bx = ax + xFirstOffset;
        cy = ay + yFirstOffset;

        return (ax < 0 || ay < 0 || bx > xLimit || cy > yLimit);

    }

}
