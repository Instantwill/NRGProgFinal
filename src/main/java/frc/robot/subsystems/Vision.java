package frc.robot.subsystems;

import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonPipelineResult;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Vision extends SubsystemBase {

    private final PhotonCamera camera = new PhotonCamera("ShooterCamera");
    private PhotonPipelineResult result;

    public Vision() {
        result = camera.getLatestResult();
    }

    public boolean hasTargets(){
        result = camera.getLatestResult();
        return result.hasTargets();
    }

    public double getPitch(){
        if(!hasTargets()){
            return 0;
        }

        return result.getBestTarget().getPitch();
    } 

    public int getAprilID(){
        if(!hasTargets()){
            return -1;
        }

        return result.getBestTarget().getFiducialId();
    }

    public double getDist(){
        if(!hasTargets()){
            return -1;
        }

        return result.getBestTarget().getBestCameraToTarget().getTranslation().getNorm();
    }

    @Override
    public void periodic() {
        var results = camera.getAllUnreadResults();
        if (!results.isEmpty()){
            result = results.get(results.size() - 1);
        }
    }
}